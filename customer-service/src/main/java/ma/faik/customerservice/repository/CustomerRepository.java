package ma.faik.customerservice.repository;

import ma.faik.customerservice.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource()
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
