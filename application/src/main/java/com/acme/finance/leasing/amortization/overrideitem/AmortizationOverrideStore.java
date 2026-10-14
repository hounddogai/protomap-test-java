package com.acme.finance.leasing.amortization.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps amortization overrides by code. */
public interface AmortizationOverrideStore {
    Optional<AmortizationOverride> find(String code);

    void save(AmortizationOverride item);

    boolean remove(String code);

    List<AmortizationOverride> list();
}
