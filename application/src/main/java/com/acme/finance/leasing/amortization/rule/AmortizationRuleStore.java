package com.acme.finance.leasing.amortization.rule;

import java.util.List;
import java.util.Optional;

/** Keeps amortization rules by code. */
public interface AmortizationRuleStore {
    Optional<AmortizationRule> find(String code);

    void save(AmortizationRule item);

    boolean remove(String code);

    List<AmortizationRule> list();
}
