package com.acme.finance.revrec.contract.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps contract allocations by code. */
public interface ContractAllocationStore {
    Optional<ContractAllocation> find(String code);

    void save(ContractAllocation item);

    boolean remove(String code);

    List<ContractAllocation> list();
}
