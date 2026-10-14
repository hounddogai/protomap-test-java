package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps global vendor spend bundles by code. */
public interface GlobalVendorSpendBundleStore {
    Optional<GlobalVendorSpendBundle> find(String code);

    void save(GlobalVendorSpendBundle item);

    boolean remove(String code);

    List<GlobalVendorSpendBundle> list();
}
