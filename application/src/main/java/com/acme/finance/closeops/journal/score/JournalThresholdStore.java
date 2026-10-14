package com.acme.finance.closeops.journal.score;

import java.util.List;
import java.util.Optional;

/** Keeps journal thresholds by code. */
public interface JournalThresholdStore {
    Optional<JournalThreshold> find(String code);

    void save(JournalThreshold item);

    boolean remove(String code);

    List<JournalThreshold> list();
}
