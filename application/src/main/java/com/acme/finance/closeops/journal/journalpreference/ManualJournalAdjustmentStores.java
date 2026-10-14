package com.acme.finance.closeops.journal.journalpreference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualJournalAdjustmentStores {
    private ManualJournalAdjustmentStores() {}

    public static ManualJournalAdjustmentStore newMemoryManualJournalAdjustmentStore() {
        return new MemoryManualJournalAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualJournalAdjustmentStore newCachedManualJournalAdjustmentStore(ManualJournalAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedManualJournalAdjustmentStore(
                inner,
                Caches.<ManualJournalAdjustment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ManualJournalAdjustment> findManualJournalAdjustments(ManualJournalAdjustmentStore store, ManualJournalAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
