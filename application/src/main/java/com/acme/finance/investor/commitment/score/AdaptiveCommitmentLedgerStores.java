package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveCommitmentLedgerStores {
    private AdaptiveCommitmentLedgerStores() {}

    public static AdaptiveCommitmentLedgerStore newMemoryAdaptiveCommitmentLedgerStore() {
        return new MemoryAdaptiveCommitmentLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveCommitmentLedgerStore newCachedAdaptiveCommitmentLedgerStore(AdaptiveCommitmentLedgerStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveCommitmentLedgerStore(
                inner,
                Caches.<AdaptiveCommitmentLedger>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveCommitmentLedger> findAdaptiveCommitmentLedgers(AdaptiveCommitmentLedgerStore store, AdaptiveCommitmentLedgerQuery query) {
        return query.apply(store.list());
    }
}
