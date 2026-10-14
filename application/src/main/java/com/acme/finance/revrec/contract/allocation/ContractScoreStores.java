package com.acme.finance.revrec.contract.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractScoreStores {
    private ContractScoreStores() {}

    public static ContractScoreStore newMemoryContractScoreStore() {
        return new MemoryContractScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractScoreStore newCachedContractScoreStore(ContractScoreStore inner, int ttl, Clock clock) {
        return new CachedContractScoreStore(inner, Caches.<ContractScore>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ContractScore> findContractScores(ContractScoreStore store, ContractScoreQuery query) {
        return query.apply(store.list());
    }
}
