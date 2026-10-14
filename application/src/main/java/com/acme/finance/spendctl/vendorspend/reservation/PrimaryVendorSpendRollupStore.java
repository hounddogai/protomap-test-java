package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps primary vendor spend rollups by code. */
public interface PrimaryVendorSpendRollupStore {
    Optional<PrimaryVendorSpendRollup> find(String code);

    void save(PrimaryVendorSpendRollup item);

    boolean remove(String code);

    List<PrimaryVendorSpendRollup> list();
}
