package com.acme.finance.spendctl.vendorspend.digest;

import java.util.List;
import java.util.Optional;

/** Keeps batched vendor spend overrides by code. */
public interface BatchedVendorSpendOverrideStore {
    Optional<BatchedVendorSpendOverride> find(String code);

    void save(BatchedVendorSpendOverride item);

    boolean remove(String code);

    List<BatchedVendorSpendOverride> list();
}
