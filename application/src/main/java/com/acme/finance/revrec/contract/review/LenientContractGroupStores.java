package com.acme.finance.revrec.contract.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientContractGroupStores {
    private LenientContractGroupStores() {}

    public static LenientContractGroupStore newMemoryLenientContractGroupStore() {
        return new MemoryLenientContractGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientContractGroupStore newCachedLenientContractGroupStore(LenientContractGroupStore inner, int ttl, Clock clock) {
        return new CachedLenientContractGroupStore(
                inner,
                Caches.<LenientContractGroup>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LenientContractGroup> findLenientContractGroups(LenientContractGroupStore store, LenientContractGroupQuery query) {
        return query.apply(store.list());
    }
}
