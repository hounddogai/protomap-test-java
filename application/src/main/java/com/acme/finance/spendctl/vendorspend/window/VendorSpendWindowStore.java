package com.acme.finance.spendctl.vendorspend.window;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend windows by code. */
public interface VendorSpendWindowStore {
    Optional<VendorSpendWindow> find(String code);

    void save(VendorSpendWindow item);

    boolean remove(String code);

    List<VendorSpendWindow> list();
}
