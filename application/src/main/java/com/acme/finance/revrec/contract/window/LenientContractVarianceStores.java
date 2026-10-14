package com.acme.finance.revrec.contract.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientContractVarianceStores {
    private LenientContractVarianceStores() {}

    public static LenientContractVarianceStore newMemoryLenientContractVarianceStore() {
        return new MemoryLenientContractVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientContractVarianceStore newCachedLenientContractVarianceStore(LenientContractVarianceStore inner, int ttl, Clock clock) {
        return new CachedLenientContractVarianceStore(
                inner,
                Caches.<LenientContractVariance>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LenientContractVariance> findLenientContractVariances(LenientContractVarianceStore store, LenientContractVarianceQuery query) {
        return query.apply(store.list());
    }
}
