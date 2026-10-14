package com.acme.finance.closeops.journal.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive journal adjustments by code. */
public interface AdaptiveJournalAdjustmentStore {
    Optional<AdaptiveJournalAdjustment> find(String code);

    void save(AdaptiveJournalAdjustment item);

    boolean remove(String code);

    List<AdaptiveJournalAdjustment> list();
}
