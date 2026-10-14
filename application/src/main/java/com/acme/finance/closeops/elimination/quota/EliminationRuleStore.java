package com.acme.finance.closeops.elimination.quota;

import java.util.List;
import java.util.Optional;

/** Keeps elimination rules by code. */
public interface EliminationRuleStore {
    Optional<EliminationRule> find(String code);

    void save(EliminationRule item);

    boolean remove(String code);

    List<EliminationRule> list();
}
