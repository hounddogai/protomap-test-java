package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.List;
import java.util.Optional;

/** Keeps rolling vendor spend variances by code. */
public interface RollingVendorSpendVarianceStore {
    Optional<RollingVendorSpendVariance> find(String code);

    void save(RollingVendorSpendVariance item);

    boolean remove(String code);

    List<RollingVendorSpendVariance> list();
}
