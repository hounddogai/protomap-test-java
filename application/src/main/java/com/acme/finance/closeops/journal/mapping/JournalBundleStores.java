package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalBundleStores {
    private JournalBundleStores() {}

    public static JournalBundleStore newMemoryJournalBundleStore() {
        return new MemoryJournalBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalBundleStore newCachedJournalBundleStore(JournalBundleStore inner, int ttl, Clock clock) {
        return new CachedJournalBundleStore(inner, Caches.<JournalBundle>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<JournalBundle> findJournalBundles(JournalBundleStore store, JournalBundleQuery query) {
        return query.apply(store.list());
    }
}
