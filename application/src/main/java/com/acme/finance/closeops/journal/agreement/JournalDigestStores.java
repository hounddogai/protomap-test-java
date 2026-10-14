package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalDigestStores {
    private JournalDigestStores() {}

    public static JournalDigestStore newMemoryJournalDigestStore() {
        return new MemoryJournalDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalDigestStore newCachedJournalDigestStore(JournalDigestStore inner, int ttl, Clock clock) {
        return new CachedJournalDigestStore(inner, Caches.<JournalDigest>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<JournalDigest> findJournalDigests(JournalDigestStore store, JournalDigestQuery query) {
        return query.apply(store.list());
    }
}
