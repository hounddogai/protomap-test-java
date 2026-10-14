package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractSegmentStores {
    private ContractSegmentStores() {}

    public static ContractSegmentStore newMemoryContractSegmentStore() {
        return new MemoryContractSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractSegmentStore newCachedContractSegmentStore(ContractSegmentStore inner, int ttl, Clock clock) {
        return new CachedContractSegmentStore(inner, Caches.<ContractSegment>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ContractSegment> findContractSegments(ContractSegmentStore store, ContractSegmentQuery query) {
        return query.apply(store.list());
    }
}
