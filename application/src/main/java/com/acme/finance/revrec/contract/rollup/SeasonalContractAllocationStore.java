package com.acme.finance.revrec.contract.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal contract allocations by code. */
public interface SeasonalContractAllocationStore {
    Optional<SeasonalContractAllocation> find(String code);

    void save(SeasonalContractAllocation item);

    boolean remove(String code);

    List<SeasonalContractAllocation> list();
}
