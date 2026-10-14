package com.acme.finance.spendctl.vendorspend.digest;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend bundles by code. */
public interface VendorSpendBundleStore {
    Optional<VendorSpendBundle> find(String code);

    void save(VendorSpendBundle item);

    boolean remove(String code);

    List<VendorSpendBundle> list();
}
