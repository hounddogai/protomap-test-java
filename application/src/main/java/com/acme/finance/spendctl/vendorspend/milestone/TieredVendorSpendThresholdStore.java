package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps tiered vendor spend thresholds by code. */
public interface TieredVendorSpendThresholdStore {
    Optional<TieredVendorSpendThreshold> find(String code);

    void save(TieredVendorSpendThreshold item);

    boolean remove(String code);

    List<TieredVendorSpendThreshold> list();
}
