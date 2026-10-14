package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.List;
import java.util.Optional;

/** Keeps weighted spend limit rules by code. */
public interface WeightedSpendLimitRuleStore {
    Optional<WeightedSpendLimitRule> find(String code);

    void save(WeightedSpendLimitRule item);

    boolean remove(String code);

    List<WeightedSpendLimitRule> list();
}
