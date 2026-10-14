package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryContractCycleStores {
    private PrimaryContractCycleStores() {}

    public static PrimaryContractCycleStore newMemoryPrimaryContractCycleStore() {
        return new MemoryPrimaryContractCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryContractCycleStore newCachedPrimaryContractCycleStore(PrimaryContractCycleStore inner, int ttl, Clock clock) {
        return new CachedPrimaryContractCycleStore(
                inner,
                Caches.<PrimaryContractCycle>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryContractCycle> findPrimaryContractCycles(PrimaryContractCycleStore store, PrimaryContractCycleQuery query) {
        return query.apply(store.list());
    }
}
