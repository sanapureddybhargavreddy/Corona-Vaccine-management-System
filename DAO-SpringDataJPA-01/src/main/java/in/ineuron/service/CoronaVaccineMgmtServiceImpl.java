package in.ineuron.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ineuron.bo.CoronaVaccine;
import in.ineuron.dao.ICoronaVaccineRepo;

@Service("service")
public class CoronaVaccineMgmtServiceImpl implements ICoronaVaccineMgmtService {

	@Autowired
	private ICoronaVaccineRepo repo;

	@Override
	public String registerVacine(CoronaVaccine vaccine) {
		System.out.println("In Memory proxy class is :: " + repo.getClass().getName());

		CoronaVaccine saveVaccine = null;
		if (vaccine != null) {
			saveVaccine = repo.save(vaccine);
		}
		return saveVaccine != null ? "vaccine registered succesfully with " + saveVaccine.getRegNo()
				: "vaccine registration failed";
	}

	@Override
	public Iterable<CoronaVaccine> registerInBatch(Iterable<CoronaVaccine> vaccines) {

		if (vaccines != null)
			return repo.saveAll(vaccines);
		else
			throw new IllegalArgumentException("batch insertion not done...");
	}

	@Override
	public Long getVaccineCount() {
		return repo.count();
	}

	@Override
	public boolean checkAvailablityByRegNo(Long regNo) {
		return repo.existsById(regNo);
	}

	@Override
	public Iterable<CoronaVaccine> fetchAllDetails() {
		return repo.findAll();
	}
 
	@Override
	public Iterable<CoronaVaccine> fetchAllDetailsByID(List<Long> ids) {
		return repo.findAllById(ids);
	}

	@Override
	public Optional<CoronaVaccine> fecthVaccineById(Long id) {
		return repo.findById(id);
	}

	@Override
	public String removeVaccineById(Long id) {
		Optional<CoronaVaccine> optional = repo.findById(id);
		if (optional.isPresent()) {
			repo.deleteById(id);
			return "record deleted having id:: " + id;
		} else
			return "record not avaialble for deletion with the id ::" + id;
	}

	@Override
	public String removeVaccineByObject(CoronaVaccine vacine) {
		Optional<CoronaVaccine> optional = repo.findById(vacine.getRegNo());
		if (optional.isPresent()) {
			repo.delete(vacine);
			return "Record deleted with the given id:: " + vacine.getRegNo();
		}
		return "Record not available for deletion with the given id :: " + vacine.getRegNo();
	}
     
	@Override
	public String removeVaccinesById(List<Long> ids) {

	    Iterable<CoronaVaccine> entities = repo.findAllById(ids);

	    int foundCount = 0;
	    for (CoronaVaccine v : entities)
	    {
	        foundCount++;
	    }

	    if (foundCount > 0) {
	        repo.deleteAllById(ids); 
	        return foundCount + " record(s) deleted successfully";
	    } else {
	        return "No records found for deletion";
	    }
	}
	    @Override
	    public String updateVaccine(CoronaVaccine vaccine) {

	        Optional<CoronaVaccine> optional = repo.findById(vaccine.getRegNo());

	        if (optional.isPresent()) {
	            repo.save(vaccine);   // ✅ This performs UPDATE
	            return "Vaccine updated with ID :: " + vaccine.getRegNo();
	        } else {
	            return "Record not found for update with ID :: " + vaccine.getRegNo();
	        }

	}
}
