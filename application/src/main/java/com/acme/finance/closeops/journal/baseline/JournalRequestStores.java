package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalRequestStores {
    private JournalRequestStores() {}

    public static JournalRequestStore newMemoryJournalRequestStore() {
        return new MemoryJournalRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalRequestStore newCachedJournalRequestStore(JournalRequestStore inner, int ttl, Clock clock) {
        return new CachedJournalRequestStore(inner, Caches.<JournalRequest>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<JournalRequest> findJournalRequests(JournalRequestStore store, JournalRequestQuery query) {
        return query.apply(store.list());
    }
}
