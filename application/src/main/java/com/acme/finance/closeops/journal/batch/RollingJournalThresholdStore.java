package com.acme.finance.closeops.journal.batch;

import java.util.List;
import java.util.Optional;

/** Keeps rolling journal thresholds by code. */
public interface RollingJournalThresholdStore {
    Optional<RollingJournalThreshold> find(String code);

    void save(RollingJournalThreshold item);

    boolean remove(String code);

    List<RollingJournalThreshold> list();
}
