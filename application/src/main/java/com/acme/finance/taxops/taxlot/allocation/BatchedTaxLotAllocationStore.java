package com.acme.finance.taxops.taxlot.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps batched tax lot allocations by code. */
public interface BatchedTaxLotAllocationStore {
    Optional<BatchedTaxLotAllocation> find(String code);

    void save(BatchedTaxLotAllocation item);

    boolean remove(String code);

    List<BatchedTaxLotAllocation> list();
}
