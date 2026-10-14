package com.acme.finance.closeops.journal.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedJournalAuditStores {
    private WeightedJournalAuditStores() {}

    public static WeightedJournalAuditStore newMemoryWeightedJournalAuditStore() {
        return new MemoryWeightedJournalAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedJournalAuditStore newCachedWeightedJournalAuditStore(WeightedJournalAuditStore inner, int ttl, Clock clock) {
        return new CachedWeightedJournalAuditStore(
                inner,
                Caches.<WeightedJournalAudit>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<WeightedJournalAudit> findWeightedJournalAudits(WeightedJournalAuditStore store, WeightedJournalAuditQuery query) {
        return query.apply(store.list());
    }
}
