package com.acme.finance.closeops.journal.journalforecast;

import java.util.List;
import java.util.Optional;

/** Keeps journal estimates by code. */
public interface JournalEstimateStore {
    Optional<JournalEstimate> find(String code);

    void save(JournalEstimate item);

    boolean remove(String code);

    List<JournalEstimate> list();
}
