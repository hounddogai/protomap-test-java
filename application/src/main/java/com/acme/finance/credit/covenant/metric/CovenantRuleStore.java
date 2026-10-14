package com.acme.finance.credit.covenant.metric;

import java.util.List;
import java.util.Optional;

/** Keeps covenant rules by code. */
public interface CovenantRuleStore {
    Optional<CovenantRule> find(String code);

    void save(CovenantRule item);

    boolean remove(String code);

    List<CovenantRule> list();
}
