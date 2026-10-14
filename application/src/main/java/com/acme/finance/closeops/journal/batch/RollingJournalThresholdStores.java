package com.acme.finance.closeops.journal.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingJournalThresholdStores {
    private RollingJournalThresholdStores() {}

    public static RollingJournalThresholdStore newMemoryRollingJournalThresholdStore() {
        return new MemoryRollingJournalThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingJournalThresholdStore newCachedRollingJournalThresholdStore(RollingJournalThresholdStore inner, int ttl, Clock clock) {
        return new CachedRollingJournalThresholdStore(
                inner,
                Caches.<RollingJournalThreshold>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RollingJournalThreshold> findRollingJournalThresholds(RollingJournalThresholdStore store, RollingJournalThresholdQuery query) {
        return query.apply(store.list());
    }
}
