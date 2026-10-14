package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingJournalDigestStores {
    private PendingJournalDigestStores() {}

    public static PendingJournalDigestStore newMemoryPendingJournalDigestStore() {
        return new MemoryPendingJournalDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingJournalDigestStore newCachedPendingJournalDigestStore(PendingJournalDigestStore inner, int ttl, Clock clock) {
        return new CachedPendingJournalDigestStore(
                inner,
                Caches.<PendingJournalDigest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingJournalDigest> findPendingJournalDigests(PendingJournalDigestStore store, PendingJournalDigestQuery query) {
        return query.apply(store.list());
    }
}
