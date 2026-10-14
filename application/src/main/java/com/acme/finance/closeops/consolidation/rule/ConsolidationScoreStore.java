package com.acme.finance.closeops.consolidation.rule;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation scores by code. */
public interface ConsolidationScoreStore {
    Optional<ConsolidationScore> find(String code);

    void save(ConsolidationScore item);

    boolean remove(String code);

    List<ConsolidationScore> list();
}
