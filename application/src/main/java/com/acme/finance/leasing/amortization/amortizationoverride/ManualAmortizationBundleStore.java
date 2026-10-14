package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.List;
import java.util.Optional;

/** Keeps manual amortization bundles by code. */
public interface ManualAmortizationBundleStore {
    Optional<ManualAmortizationBundle> find(String code);

    void save(ManualAmortizationBundle item);

    boolean remove(String code);

    List<ManualAmortizationBundle> list();
}
