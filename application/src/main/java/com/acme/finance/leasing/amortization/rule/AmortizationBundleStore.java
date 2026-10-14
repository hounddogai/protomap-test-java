package com.acme.finance.leasing.amortization.rule;

import java.util.List;
import java.util.Optional;

/** Keeps amortization bundles by code. */
public interface AmortizationBundleStore {
    Optional<AmortizationBundle> find(String code);

    void save(AmortizationBundle item);

    boolean remove(String code);

    List<AmortizationBundle> list();
}
