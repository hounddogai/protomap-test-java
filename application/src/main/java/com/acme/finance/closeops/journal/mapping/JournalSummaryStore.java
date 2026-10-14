package com.acme.finance.closeops.journal.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps journal summaries by code. */
public interface JournalSummaryStore {
    Optional<JournalSummary> find(String code);

    void save(JournalSummary item);

    boolean remove(String code);

    List<JournalSummary> list();
}
