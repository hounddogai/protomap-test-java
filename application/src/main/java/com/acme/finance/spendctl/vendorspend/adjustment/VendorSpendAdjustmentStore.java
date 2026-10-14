package com.acme.finance.spendctl.vendorspend.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend adjustments by code. */
public interface VendorSpendAdjustmentStore {
    Optional<VendorSpendAdjustment> find(String code);

    void save(VendorSpendAdjustment item);

    boolean remove(String code);

    List<VendorSpendAdjustment> list();
}
