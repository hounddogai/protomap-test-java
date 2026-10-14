package com.acme.finance.leasing.amortization.variance;

import java.util.List;
import java.util.Optional;

/** Keeps amortization allocations by code. */
public interface AmortizationAllocationStore {
    Optional<AmortizationAllocation> find(String code);

    void save(AmortizationAllocation item);

    boolean remove(String code);

    List<AmortizationAllocation> list();
}
