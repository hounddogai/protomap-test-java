package com.acme.finance.spendctl.vendorspend.budget;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend entries by code. */
public interface VendorSpendEntryStore {
    Optional<VendorSpendEntry> find(String code);

    void save(VendorSpendEntry item);

    boolean remove(String code);

    List<VendorSpendEntry> list();
}
