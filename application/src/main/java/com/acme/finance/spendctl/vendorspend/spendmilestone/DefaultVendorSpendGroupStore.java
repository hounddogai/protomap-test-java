package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.List;
import java.util.Optional;

/** Keeps default vendor spend groups by code. */
public interface DefaultVendorSpendGroupStore {
    Optional<DefaultVendorSpendGroup> find(String code);

    void save(DefaultVendorSpendGroup item);

    boolean remove(String code);

    List<DefaultVendorSpendGroup> list();
}
