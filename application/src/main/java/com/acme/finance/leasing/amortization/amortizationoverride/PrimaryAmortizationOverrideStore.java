package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.List;
import java.util.Optional;

/** Keeps primary amortization overrides by code. */
public interface PrimaryAmortizationOverrideStore {
    Optional<PrimaryAmortizationOverride> find(String code);

    void save(PrimaryAmortizationOverride item);

    boolean remove(String code);

    List<PrimaryAmortizationOverride> list();
}
