package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalWithholdingCheckpointStores {
    private GlobalWithholdingCheckpointStores() {}

    public static GlobalWithholdingCheckpointStore newMemoryGlobalWithholdingCheckpointStore() {
        return new MemoryGlobalWithholdingCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalWithholdingCheckpointStore newCachedGlobalWithholdingCheckpointStore(GlobalWithholdingCheckpointStore inner, int ttl, Clock clock) {
        return new CachedGlobalWithholdingCheckpointStore(
                inner,
                Caches.<GlobalWithholdingCheckpoint>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalWithholdingCheckpoint> findGlobalWithholdingCheckpoints(GlobalWithholdingCheckpointStore store, GlobalWithholdingCheckpointQuery query) {
        return query.apply(store.list());
    }
}
