package com.acme.finance.regreport.submission.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalSubmissionCycleStores {
    private GlobalSubmissionCycleStores() {}

    public static GlobalSubmissionCycleStore newMemoryGlobalSubmissionCycleStore() {
        return new MemoryGlobalSubmissionCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalSubmissionCycleStore newCachedGlobalSubmissionCycleStore(GlobalSubmissionCycleStore inner, int ttl, Clock clock) {
        return new CachedGlobalSubmissionCycleStore(
                inner,
                Caches.<GlobalSubmissionCycle>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<GlobalSubmissionCycle> findGlobalSubmissionCycles(GlobalSubmissionCycleStore store, GlobalSubmissionCycleQuery query) {
        return query.apply(store.list());
    }
}
