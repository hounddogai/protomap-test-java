package com.acme.finance.closeops.consolidation.rule;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation rules by code. */
public interface ConsolidationRuleStore {
    Optional<ConsolidationRule> find(String code);

    void save(ConsolidationRule item);

    boolean remove(String code);

    List<ConsolidationRule> list();
}
