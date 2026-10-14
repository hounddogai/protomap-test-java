package com.acme.finance.revrec.contract.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps weighted contract assignments by code. */
public interface WeightedContractAssignmentStore {
    Optional<WeightedContractAssignment> find(String code);

    void save(WeightedContractAssignment item);

    boolean remove(String code);

    List<WeightedContractAssignment> list();
}
