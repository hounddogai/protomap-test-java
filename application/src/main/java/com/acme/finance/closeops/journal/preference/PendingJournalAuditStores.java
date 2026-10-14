package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingJournalAuditStores {
    private PendingJournalAuditStores() {}

    public static PendingJournalAuditStore newMemoryPendingJournalAuditStore() {
        return new MemoryPendingJournalAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingJournalAuditStore newCachedPendingJournalAuditStore(PendingJournalAuditStore inner, int ttl, Clock clock) {
        return new CachedPendingJournalAuditStore(inner, Caches.<PendingJournalAudit>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PendingJournalAudit> findPendingJournalAudits(PendingJournalAuditStore store, PendingJournalAuditQuery query) {
        return query.apply(store.list());
    }
}
