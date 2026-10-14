package com.acme.finance.revrec.billing.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps billing allocations by code. */
public interface BillingAllocationStore {
    Optional<BillingAllocation> find(String code);

    void save(BillingAllocation item);

    boolean remove(String code);

    List<BillingAllocation> list();
}
