package com.acme.finance.closeops.journal.metric;

import java.util.List;
import java.util.Optional;

/** Keeps journal drafts by code. */
public interface JournalDraftStore {
    Optional<JournalDraft> find(String code);

    void save(JournalDraft item);

    boolean remove(String code);

    List<JournalDraft> list();
}
