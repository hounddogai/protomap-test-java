package com.acme.finance.closeops.journal.journalpreference;

import java.util.List;
import java.util.Optional;

/** Keeps manual journal adjustments by code. */
public interface ManualJournalAdjustmentStore {
    Optional<ManualJournalAdjustment> find(String code);

    void save(ManualJournalAdjustment item);

    boolean remove(String code);

    List<ManualJournalAdjustment> list();
}
