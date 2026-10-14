package com.acme.finance.spendctl.vendorspend.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend thresholds by code. */
public interface VendorSpendThresholdStore {
    Optional<VendorSpendThreshold> find(String code);

    void save(VendorSpendThreshold item);

    boolean remove(String code);

    List<VendorSpendThreshold> list();
}
