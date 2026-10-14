package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineCheckpointStores {
    private CreditLineCheckpointStores() {}

    public static CreditLineCheckpointStore newMemoryCreditLineCheckpointStore() {
        return new MemoryCreditLineCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineCheckpointStore newCachedCreditLineCheckpointStore(CreditLineCheckpointStore inner, int ttl, Clock clock) {
        return new CachedCreditLineCheckpointStore(
                inner,
                Caches.<CreditLineCheckpoint>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CreditLineCheckpoint> findCreditLineCheckpoints(CreditLineCheckpointStore store, CreditLineCheckpointQuery query) {
        return query.apply(store.list());
    }
}
