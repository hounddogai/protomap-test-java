package com.acme.finance.investor.commitment.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalCommitmentMappingStores {
    private GlobalCommitmentMappingStores() {}

    public static GlobalCommitmentMappingStore newMemoryGlobalCommitmentMappingStore() {
        return new MemoryGlobalCommitmentMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalCommitmentMappingStore newCachedGlobalCommitmentMappingStore(GlobalCommitmentMappingStore inner, int ttl, Clock clock) {
        return new CachedGlobalCommitmentMappingStore(
                inner,
                Caches.<GlobalCommitmentMapping>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalCommitmentMapping> findGlobalCommitmentMappings(GlobalCommitmentMappingStore store, GlobalCommitmentMappingQuery query) {
        return query.apply(store.list());
    }
}
