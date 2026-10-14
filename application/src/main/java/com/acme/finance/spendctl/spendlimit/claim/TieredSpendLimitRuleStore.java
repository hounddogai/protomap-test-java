package com.acme.finance.spendctl.spendlimit.claim;

import java.util.List;
import java.util.Optional;

/** Keeps tiered spend limit rules by code. */
public interface TieredSpendLimitRuleStore {
    Optional<TieredSpendLimitRule> find(String code);

    void save(TieredSpendLimitRule item);

    boolean remove(String code);

    List<TieredSpendLimitRule> list();
}
