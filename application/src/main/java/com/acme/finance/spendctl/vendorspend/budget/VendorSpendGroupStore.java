package com.acme.finance.spendctl.vendorspend.budget;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend groups by code. */
public interface VendorSpendGroupStore {
    Optional<VendorSpendGroup> find(String code);

    void save(VendorSpendGroup item);

    boolean remove(String code);

    List<VendorSpendGroup> list();
}
