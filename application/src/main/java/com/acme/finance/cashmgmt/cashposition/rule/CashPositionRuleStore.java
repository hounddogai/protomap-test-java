package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.List;
import java.util.Optional;

/** Keeps cash position rules by code. */
public interface CashPositionRuleStore {
    Optional<CashPositionRule> find(String code);

    void save(CashPositionRule item);

    boolean remove(String code);

    List<CashPositionRule> list();
}
