package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend baselines by code. */
public interface VendorSpendBaselineStore {
    Optional<VendorSpendBaseline> find(String code);

    void save(VendorSpendBaseline item);

    boolean remove(String code);

    List<VendorSpendBaseline> list();
}
