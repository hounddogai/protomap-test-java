package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalBaselineStores {
    private JournalBaselineStores() {}

    public static JournalBaselineStore newMemoryJournalBaselineStore() {
        return new MemoryJournalBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalBaselineStore newCachedJournalBaselineStore(JournalBaselineStore inner, int ttl, Clock clock) {
        return new CachedJournalBaselineStore(inner, Caches.<JournalBaseline>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<JournalBaseline> findJournalBaselines(JournalBaselineStore store, JournalBaselineQuery query) {
        return query.apply(store.list());
    }
}
