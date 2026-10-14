package com.acme.finance.spendctl.vendorspend.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend allocations by code. */
public interface VendorSpendAllocationStore {
    Optional<VendorSpendAllocation> find(String code);

    void save(VendorSpendAllocation item);

    boolean remove(String code);

    List<VendorSpendAllocation> list();
}
