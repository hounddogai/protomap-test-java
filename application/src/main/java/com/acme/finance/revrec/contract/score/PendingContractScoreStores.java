package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingContractScoreStores {
    private PendingContractScoreStores() {}

    public static PendingContractScoreStore newMemoryPendingContractScoreStore() {
        return new MemoryPendingContractScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingContractScoreStore newCachedPendingContractScoreStore(PendingContractScoreStore inner, int ttl, Clock clock) {
        return new CachedPendingContractScoreStore(
                inner,
                Caches.<PendingContractScore>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingContractScore> findPendingContractScores(PendingContractScoreStore store, PendingContractScoreQuery query) {
        return query.apply(store.list());
    }
}
