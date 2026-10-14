package com.acme.finance.revrec.contract.contractbundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedContractBundleStores {
    private BatchedContractBundleStores() {}

    public static BatchedContractBundleStore newMemoryBatchedContractBundleStore() {
        return new MemoryBatchedContractBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedContractBundleStore newCachedBatchedContractBundleStore(BatchedContractBundleStore inner, int ttl, Clock clock) {
        return new CachedBatchedContractBundleStore(
                inner,
                Caches.<BatchedContractBundle>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BatchedContractBundle> findBatchedContractBundles(BatchedContractBundleStore store, BatchedContractBundleQuery query) {
        return query.apply(store.list());
    }
}
