package com.acme.finance.closeops.consolidation.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation bundles by code. */
public interface ConsolidationBundleStore {
    Optional<ConsolidationBundle> find(String code);

    void save(ConsolidationBundle item);

    boolean remove(String code);

    List<ConsolidationBundle> list();
}
