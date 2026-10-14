package com.acme.finance.spendctl.vendorspend.plan;

import java.util.List;
import java.util.Optional;

/** Keeps lenient vendor spend baselines by code. */
public interface LenientVendorSpendBaselineStore {
    Optional<LenientVendorSpendBaseline> find(String code);

    void save(LenientVendorSpendBaseline item);

    boolean remove(String code);

    List<LenientVendorSpendBaseline> list();
}
