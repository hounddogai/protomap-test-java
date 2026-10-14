package com.acme.finance.closeops.journal.journalpreference;

import java.util.List;
import java.util.Optional;

/** Keeps strict journal preferences by code. */
public interface StrictJournalPreferenceStore {
    Optional<StrictJournalPreference> find(String code);

    void save(StrictJournalPreference item);

    boolean remove(String code);

    List<StrictJournalPreference> list();
}
