package com.acme.finance.closeops.journal.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps journal baselines by code. */
public interface JournalBaselineStore {
    Optional<JournalBaseline> find(String code);

    void save(JournalBaseline item);

    boolean remove(String code);

    List<JournalBaseline> list();
}
