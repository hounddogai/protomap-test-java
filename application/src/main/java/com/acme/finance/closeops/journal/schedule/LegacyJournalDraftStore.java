package com.acme.finance.closeops.journal.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps legacy journal drafts by code. */
public interface LegacyJournalDraftStore {
    Optional<LegacyJournalDraft> find(String code);

    void save(LegacyJournalDraft item);

    boolean remove(String code);

    List<LegacyJournalDraft> list();
}
