package com.acme.finance.cashmgmt.cashposition.positionrule;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal cash position rules by code. */
public interface SeasonalCashPositionRuleStore {
    Optional<SeasonalCashPositionRule> find(String code);

    void save(SeasonalCashPositionRule item);

    boolean remove(String code);

    List<SeasonalCashPositionRule> list();
}
