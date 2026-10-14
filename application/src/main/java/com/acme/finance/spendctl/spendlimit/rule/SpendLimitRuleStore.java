package com.acme.finance.spendctl.spendlimit.rule;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit rules by code. */
public interface SpendLimitRuleStore {
    Optional<SpendLimitRule> find(String code);

    void save(SpendLimitRule item);

    boolean remove(String code);

    List<SpendLimitRule> list();
}
