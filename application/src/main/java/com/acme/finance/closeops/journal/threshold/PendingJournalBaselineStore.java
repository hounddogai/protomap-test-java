package com.acme.finance.closeops.journal.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps pending journal baselines by code. */
public interface PendingJournalBaselineStore {
    Optional<PendingJournalBaseline> find(String code);

    void save(PendingJournalBaseline item);

    boolean remove(String code);

    List<PendingJournalBaseline> list();
}
