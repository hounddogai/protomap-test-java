package com.acme.finance.spendctl.vendorspend.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend variances by code. */
public interface VendorSpendVarianceStore {
    Optional<VendorSpendVariance> find(String code);

    void save(VendorSpendVariance item);

    boolean remove(String code);

    List<VendorSpendVariance> list();
}
