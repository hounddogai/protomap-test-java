package com.acme.finance.credit.covenant.rule;

import java.util.List;
import java.util.Optional;

/** Keeps fallback covenant rules by code. */
public interface FallbackCovenantRuleStore {
    Optional<FallbackCovenantRule> find(String code);

    void save(FallbackCovenantRule item);

    boolean remove(String code);

    List<FallbackCovenantRule> list();
}
