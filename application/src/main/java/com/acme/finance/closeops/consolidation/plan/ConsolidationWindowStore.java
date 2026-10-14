package com.acme.finance.closeops.consolidation.plan;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation windows by code. */
public interface ConsolidationWindowStore {
    Optional<ConsolidationWindow> find(String code);

    void save(ConsolidationWindow item);

    boolean remove(String code);

    List<ConsolidationWindow> list();
}
