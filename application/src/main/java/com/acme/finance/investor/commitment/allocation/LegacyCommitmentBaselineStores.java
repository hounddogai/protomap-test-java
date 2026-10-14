package com.acme.finance.investor.commitment.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyCommitmentBaselineStores {
    private LegacyCommitmentBaselineStores() {}

    public static LegacyCommitmentBaselineStore newMemoryLegacyCommitmentBaselineStore() {
        return new MemoryLegacyCommitmentBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyCommitmentBaselineStore newCachedLegacyCommitmentBaselineStore(LegacyCommitmentBaselineStore inner, int ttl, Clock clock) {
        return new CachedLegacyCommitmentBaselineStore(
                inner,
                Caches.<LegacyCommitmentBaseline>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LegacyCommitmentBaseline> findLegacyCommitmentBaselines(LegacyCommitmentBaselineStore store, LegacyCommitmentBaselineQuery query) {
        return query.apply(store.list());
    }
}
