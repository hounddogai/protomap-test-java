package com.acme.finance.revrec.contract.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps contract assignments by code. */
public interface ContractAssignmentStore {
    Optional<ContractAssignment> find(String code);

    void save(ContractAssignment item);

    boolean remove(String code);

    List<ContractAssignment> list();
}
