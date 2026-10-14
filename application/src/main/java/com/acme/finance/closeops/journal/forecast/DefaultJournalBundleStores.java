package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultJournalBundleStores {
    private DefaultJournalBundleStores() {}

    public static DefaultJournalBundleStore newMemoryDefaultJournalBundleStore() {
        return new MemoryDefaultJournalBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultJournalBundleStore newCachedDefaultJournalBundleStore(DefaultJournalBundleStore inner, int ttl, Clock clock) {
        return new CachedDefaultJournalBundleStore(
                inner,
                Caches.<DefaultJournalBundle>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DefaultJournalBundle> findDefaultJournalBundles(DefaultJournalBundleStore store, DefaultJournalBundleQuery query) {
        return query.apply(store.list());
    }
}
