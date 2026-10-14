package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingJournalBaselineStores {
    private PendingJournalBaselineStores() {}

    public static PendingJournalBaselineStore newMemoryPendingJournalBaselineStore() {
        return new MemoryPendingJournalBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingJournalBaselineStore newCachedPendingJournalBaselineStore(PendingJournalBaselineStore inner, int ttl, Clock clock) {
        return new CachedPendingJournalBaselineStore(
                inner,
                Caches.<PendingJournalBaseline>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingJournalBaseline> findPendingJournalBaselines(PendingJournalBaselineStore store, PendingJournalBaselineQuery query) {
        return query.apply(store.list());
    }
}
