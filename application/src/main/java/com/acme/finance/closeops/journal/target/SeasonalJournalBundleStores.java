package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalJournalBundleStores {
    private SeasonalJournalBundleStores() {}

    public static SeasonalJournalBundleStore newMemorySeasonalJournalBundleStore() {
        return new MemorySeasonalJournalBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalJournalBundleStore newCachedSeasonalJournalBundleStore(SeasonalJournalBundleStore inner, int ttl, Clock clock) {
        return new CachedSeasonalJournalBundleStore(
                inner,
                Caches.<SeasonalJournalBundle>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalJournalBundle> findSeasonalJournalBundles(SeasonalJournalBundleStore store, SeasonalJournalBundleQuery query) {
        return query.apply(store.list());
    }
}
