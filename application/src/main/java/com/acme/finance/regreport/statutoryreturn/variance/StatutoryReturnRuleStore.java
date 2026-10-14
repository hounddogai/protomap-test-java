package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return rules by code. */
public interface StatutoryReturnRuleStore {
    Optional<StatutoryReturnRule> find(String code);

    void save(StatutoryReturnRule item);

    boolean remove(String code);

    List<StatutoryReturnRule> list();
}
