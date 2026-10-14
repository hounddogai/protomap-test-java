package com.acme.finance.spendctl.vendorspend.variance;

import java.util.List;
import java.util.Optional;

/** Keeps manual vendor spend variances by code. */
public interface ManualVendorSpendVarianceStore {
    Optional<ManualVendorSpendVariance> find(String code);

    void save(ManualVendorSpendVariance item);

    boolean remove(String code);

    List<ManualVendorSpendVariance> list();
}
