package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedCommitmentMappingStores {
    private CappedCommitmentMappingStores() {}

    public static CappedCommitmentMappingStore newMemoryCappedCommitmentMappingStore() {
        return new MemoryCappedCommitmentMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedCommitmentMappingStore newCachedCappedCommitmentMappingStore(CappedCommitmentMappingStore inner, int ttl, Clock clock) {
        return new CachedCappedCommitmentMappingStore(
                inner,
                Caches.<CappedCommitmentMapping>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<CappedCommitmentMapping> findCappedCommitmentMappings(CappedCommitmentMappingStore store, CappedCommitmentMappingQuery query) {
        return query.apply(store.list());
    }
}
