package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps manual vendor spend thresholds by code. */
public interface ManualVendorSpendThresholdStore {
    Optional<ManualVendorSpendThreshold> find(String code);

    void save(ManualVendorSpendThreshold item);

    boolean remove(String code);

    List<ManualVendorSpendThreshold> list();
}
