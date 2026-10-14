package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedStatutoryReturnClaimStores {
    private BatchedStatutoryReturnClaimStores() {}

    public static BatchedStatutoryReturnClaimStore newMemoryBatchedStatutoryReturnClaimStore() {
        return new MemoryBatchedStatutoryReturnClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedStatutoryReturnClaimStore newCachedBatchedStatutoryReturnClaimStore(BatchedStatutoryReturnClaimStore inner, int ttl, Clock clock) {
        return new CachedBatchedStatutoryReturnClaimStore(
                inner,
                Caches.<BatchedStatutoryReturnClaim>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BatchedStatutoryReturnClaim> findBatchedStatutoryReturnClaims(BatchedStatutoryReturnClaimStore store, BatchedStatutoryReturnClaimQuery query) {
        return query.apply(store.list());
    }
}
