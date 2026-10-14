package com.acme.finance.closeops.journal.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps regional journal drafts by code. */
public interface RegionalJournalDraftStore {
    Optional<RegionalJournalDraft> find(String code);

    void save(RegionalJournalDraft item);

    boolean remove(String code);

    List<RegionalJournalDraft> list();
}
