package com.acme.finance.revrec.deferral.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedDeferralCheckpointStores {
    private CappedDeferralCheckpointStores() {}

    public static CappedDeferralCheckpointStore newMemoryCappedDeferralCheckpointStore() {
        return new MemoryCappedDeferralCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedDeferralCheckpointStore newCachedCappedDeferralCheckpointStore(CappedDeferralCheckpointStore inner, int ttl, Clock clock) {
        return new CachedCappedDeferralCheckpointStore(
                inner,
                Caches.<CappedDeferralCheckpoint>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CappedDeferralCheckpoint> findCappedDeferralCheckpoints(CappedDeferralCheckpointStore store, CappedDeferralCheckpointQuery query) {
        return query.apply(store.list());
    }
}
