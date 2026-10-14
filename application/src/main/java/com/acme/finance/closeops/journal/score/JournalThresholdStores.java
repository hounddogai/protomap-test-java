package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalThresholdStores {
    private JournalThresholdStores() {}

    public static JournalThresholdStore newMemoryJournalThresholdStore() {
        return new MemoryJournalThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalThresholdStore newCachedJournalThresholdStore(JournalThresholdStore inner, int ttl, Clock clock) {
        return new CachedJournalThresholdStore(inner, Caches.<JournalThreshold>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<JournalThreshold> findJournalThresholds(JournalThresholdStore store, JournalThresholdQuery query) {
        return query.apply(store.list());
    }
}
