package com.acme.finance.leasing.rightofuse.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseCheckpointStores {
    private RightOfUseCheckpointStores() {}

    public static RightOfUseCheckpointStore newMemoryRightOfUseCheckpointStore() {
        return new MemoryRightOfUseCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseCheckpointStore newCachedRightOfUseCheckpointStore(RightOfUseCheckpointStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseCheckpointStore(
                inner,
                Caches.<RightOfUseCheckpoint>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RightOfUseCheckpoint> findRightOfUseCheckpoints(RightOfUseCheckpointStore store, RightOfUseCheckpointQuery query) {
        return query.apply(store.list());
    }
}
