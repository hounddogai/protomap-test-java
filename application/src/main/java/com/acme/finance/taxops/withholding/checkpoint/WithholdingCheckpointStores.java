package com.acme.finance.taxops.withholding.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingCheckpointStores {
    private WithholdingCheckpointStores() {}

    public static WithholdingCheckpointStore newMemoryWithholdingCheckpointStore() {
        return new MemoryWithholdingCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingCheckpointStore newCachedWithholdingCheckpointStore(WithholdingCheckpointStore inner, int ttl, Clock clock) {
        return new CachedWithholdingCheckpointStore(
                inner,
                Caches.<WithholdingCheckpoint>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WithholdingCheckpoint> findWithholdingCheckpoints(WithholdingCheckpointStore store, WithholdingCheckpointQuery query) {
        return query.apply(store.list());
    }
}
