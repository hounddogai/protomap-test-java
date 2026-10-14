package com.acme.finance.regreport.validation.validationrequest;

import java.util.List;
import java.util.Optional;

/** Keeps validation allocations by code. */
public interface ValidationAllocationStore {
    Optional<ValidationAllocation> find(String code);

    void save(ValidationAllocation item);

    boolean remove(String code);

    List<ValidationAllocation> list();
}
