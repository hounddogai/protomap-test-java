package com.acme.finance.closeops.journal.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps lenient journal thresholds by code. */
public interface LenientJournalThresholdStore {
    Optional<LenientJournalThreshold> find(String code);

    void save(LenientJournalThreshold item);

    boolean remove(String code);

    List<LenientJournalThreshold> list();
}
