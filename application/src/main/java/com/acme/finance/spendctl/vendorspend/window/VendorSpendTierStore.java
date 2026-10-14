package com.acme.finance.spendctl.vendorspend.window;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend tiers by code. */
public interface VendorSpendTierStore {
    Optional<VendorSpendTier> find(String code);

    void save(VendorSpendTier item);

    boolean remove(String code);

    List<VendorSpendTier> list();
}
