package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveJournalAuditStores {
    private AdaptiveJournalAuditStores() {}

    public static AdaptiveJournalAuditStore newMemoryAdaptiveJournalAuditStore() {
        return new MemoryAdaptiveJournalAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveJournalAuditStore newCachedAdaptiveJournalAuditStore(AdaptiveJournalAuditStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveJournalAuditStore(
                inner,
                Caches.<AdaptiveJournalAudit>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveJournalAudit> findAdaptiveJournalAudits(AdaptiveJournalAuditStore store, AdaptiveJournalAuditQuery query) {
        return query.apply(store.list());
    }
}
