package com.acme.finance.revrec.contract.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientContractTargetStores {
    private LenientContractTargetStores() {}

    public static LenientContractTargetStore newMemoryLenientContractTargetStore() {
        return new MemoryLenientContractTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientContractTargetStore newCachedLenientContractTargetStore(LenientContractTargetStore inner, int ttl, Clock clock) {
        return new CachedLenientContractTargetStore(
                inner,
                Caches.<LenientContractTarget>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LenientContractTarget> findLenientContractTargets(LenientContractTargetStore store, LenientContractTargetQuery query) {
        return query.apply(store.list());
    }
}
