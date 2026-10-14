package com.acme.finance.closeops.journal.preference;

import java.util.List;
import java.util.Optional;

/** Keeps weighted journal preferences by code. */
public interface WeightedJournalPreferenceStore {
    Optional<WeightedJournalPreference> find(String code);

    void save(WeightedJournalPreference item);

    boolean remove(String code);

    List<WeightedJournalPreference> list();
}
