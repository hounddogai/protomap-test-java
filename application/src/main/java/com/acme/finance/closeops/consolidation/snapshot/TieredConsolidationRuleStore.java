package com.acme.finance.closeops.consolidation.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps tiered consolidation rules by code. */
public interface TieredConsolidationRuleStore {
    Optional<TieredConsolidationRule> find(String code);

    void save(TieredConsolidationRule item);

    boolean remove(String code);

    List<TieredConsolidationRule> list();
}
