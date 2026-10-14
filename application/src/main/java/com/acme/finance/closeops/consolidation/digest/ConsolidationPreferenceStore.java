package com.acme.finance.closeops.consolidation.digest;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation preferences by code. */
public interface ConsolidationPreferenceStore {
    Optional<ConsolidationPreference> find(String code);

    void save(ConsolidationPreference item);

    boolean remove(String code);

    List<ConsolidationPreference> list();
}
