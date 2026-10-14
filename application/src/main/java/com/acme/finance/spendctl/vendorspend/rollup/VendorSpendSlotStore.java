package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend slots by code. */
public interface VendorSpendSlotStore {
    Optional<VendorSpendSlot> find(String code);

    void save(VendorSpendSlot item);

    boolean remove(String code);

    List<VendorSpendSlot> list();
}
