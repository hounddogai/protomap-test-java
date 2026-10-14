package com.acme.finance.regreport.statutoryreturn.returndraft;

import java.util.List;
import java.util.Optional;

/** Keeps tiered statutory return allocations by code. */
public interface TieredStatutoryReturnAllocationStore {
    Optional<TieredStatutoryReturnAllocation> find(String code);

    void save(TieredStatutoryReturnAllocation item);

    boolean remove(String code);

    List<TieredStatutoryReturnAllocation> list();
}
