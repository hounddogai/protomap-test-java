package com.acme.finance.spendctl.spendlimit.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitCheckpointStores {
    private SpendLimitCheckpointStores() {}

    public static SpendLimitCheckpointStore newMemorySpendLimitCheckpointStore() {
        return new MemorySpendLimitCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitCheckpointStore newCachedSpendLimitCheckpointStore(SpendLimitCheckpointStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitCheckpointStore(
                inner,
                Caches.<SpendLimitCheckpoint>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<SpendLimitCheckpoint> findSpendLimitCheckpoints(SpendLimitCheckpointStore store, SpendLimitCheckpointQuery query) {
        return query.apply(store.list());
    }
}
