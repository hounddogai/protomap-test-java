package com.acme.finance.revrec.contract.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredContractCycleStores {
    private TieredContractCycleStores() {}

    public static TieredContractCycleStore newMemoryTieredContractCycleStore() {
        return new MemoryTieredContractCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredContractCycleStore newCachedTieredContractCycleStore(TieredContractCycleStore inner, int ttl, Clock clock) {
        return new CachedTieredContractCycleStore(
                inner,
                Caches.<TieredContractCycle>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<TieredContractCycle> findTieredContractCycles(TieredContractCycleStore store, TieredContractCycleQuery query) {
        return query.apply(store.list());
    }
}
