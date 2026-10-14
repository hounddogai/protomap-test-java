package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientJournalThresholdStores {
    private LenientJournalThresholdStores() {}

    public static LenientJournalThresholdStore newMemoryLenientJournalThresholdStore() {
        return new MemoryLenientJournalThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientJournalThresholdStore newCachedLenientJournalThresholdStore(LenientJournalThresholdStore inner, int ttl, Clock clock) {
        return new CachedLenientJournalThresholdStore(
                inner,
                Caches.<LenientJournalThreshold>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LenientJournalThreshold> findLenientJournalThresholds(LenientJournalThresholdStore store, LenientJournalThresholdQuery query) {
        return query.apply(store.list());
    }
}
