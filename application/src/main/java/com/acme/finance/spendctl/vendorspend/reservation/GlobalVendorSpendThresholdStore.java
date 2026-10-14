package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps global vendor spend thresholds by code. */
public interface GlobalVendorSpendThresholdStore {
    Optional<GlobalVendorSpendThreshold> find(String code);

    void save(GlobalVendorSpendThreshold item);

    boolean remove(String code);

    List<GlobalVendorSpendThreshold> list();
}
