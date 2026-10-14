package com.acme.finance.investor.nav.rule;

import java.util.List;
import java.util.Optional;

/** Keeps tiered nav rules by code. */
public interface TieredNavRuleStore {
    Optional<TieredNavRule> find(String code);

    void save(TieredNavRule item);

    boolean remove(String code);

    List<TieredNavRule> list();
}
