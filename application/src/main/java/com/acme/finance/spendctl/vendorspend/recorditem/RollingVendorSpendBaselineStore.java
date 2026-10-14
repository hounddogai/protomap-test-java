package com.acme.finance.spendctl.vendorspend.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps rolling vendor spend baselines by code. */
public interface RollingVendorSpendBaselineStore {
    Optional<RollingVendorSpendBaseline> find(String code);

    void save(RollingVendorSpendBaseline item);

    boolean remove(String code);

    List<RollingVendorSpendBaseline> list();
}
