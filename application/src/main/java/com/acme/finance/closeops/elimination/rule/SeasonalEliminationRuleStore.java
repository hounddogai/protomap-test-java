package com.acme.finance.closeops.elimination.rule;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal elimination rules by code. */
public interface SeasonalEliminationRuleStore {
    Optional<SeasonalEliminationRule> find(String code);

    void save(SeasonalEliminationRule item);

    boolean remove(String code);

    List<SeasonalEliminationRule> list();
}
