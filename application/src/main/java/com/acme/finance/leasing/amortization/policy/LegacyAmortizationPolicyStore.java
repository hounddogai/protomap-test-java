package com.acme.finance.leasing.amortization.policy;

import java.util.List;
import java.util.Optional;

/** Keeps legacy amortization policies by code. */
public interface LegacyAmortizationPolicyStore {
    Optional<LegacyAmortizationPolicy> find(String code);

    void save(LegacyAmortizationPolicy item);

    boolean remove(String code);

    List<LegacyAmortizationPolicy> list();
}
