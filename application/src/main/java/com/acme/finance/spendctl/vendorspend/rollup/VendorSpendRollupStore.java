package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend rollups by code. */
public interface VendorSpendRollupStore {
    Optional<VendorSpendRollup> find(String code);

    void save(VendorSpendRollup item);

    boolean remove(String code);

    List<VendorSpendRollup> list();
}
