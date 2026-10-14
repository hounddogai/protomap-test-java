package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.List;
import java.util.Optional;

/** Keeps regional amortization rules by code. */
public interface RegionalAmortizationRuleStore {
    Optional<RegionalAmortizationRule> find(String code);

    void save(RegionalAmortizationRule item);

    boolean remove(String code);

    List<RegionalAmortizationRule> list();
}
