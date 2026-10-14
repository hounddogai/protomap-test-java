package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.List;
import java.util.Optional;

/** Keeps weighted amortization overrides by code. */
public interface WeightedAmortizationOverrideStore {
    Optional<WeightedAmortizationOverride> find(String code);

    void save(WeightedAmortizationOverride item);

    boolean remove(String code);

    List<WeightedAmortizationOverride> list();
}
