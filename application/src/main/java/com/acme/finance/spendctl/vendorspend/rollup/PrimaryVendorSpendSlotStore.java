package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps primary vendor spend slots by code. */
public interface PrimaryVendorSpendSlotStore {
    Optional<PrimaryVendorSpendSlot> find(String code);

    void save(PrimaryVendorSpendSlot item);

    boolean remove(String code);

    List<PrimaryVendorSpendSlot> list();
}
