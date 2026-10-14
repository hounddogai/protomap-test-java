package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend profiles by code. */
public interface VendorSpendProfileStore {
    Optional<VendorSpendProfile> find(String code);

    void save(VendorSpendProfile item);

    boolean remove(String code);

    List<VendorSpendProfile> list();
}
