package com.acme.finance.closeops.elimination.preference;

import java.util.List;
import java.util.Optional;

/** Keeps elimination preferences by code. */
public interface EliminationPreferenceStore {
    Optional<EliminationPreference> find(String code);

    void save(EliminationPreference item);

    boolean remove(String code);

    List<EliminationPreference> list();
}
