package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimarySpendLimitTargetStores {
    private PrimarySpendLimitTargetStores() {}

    public static PrimarySpendLimitTargetStore newMemoryPrimarySpendLimitTargetStore() {
        return new MemoryPrimarySpendLimitTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimarySpendLimitTargetStore newCachedPrimarySpendLimitTargetStore(PrimarySpendLimitTargetStore inner, int ttl, Clock clock) {
        return new CachedPrimarySpendLimitTargetStore(
                inner,
                Caches.<PrimarySpendLimitTarget>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PrimarySpendLimitTarget> findPrimarySpendLimitTargets(PrimarySpendLimitTargetStore store, PrimarySpendLimitTargetQuery query) {
        return query.apply(store.list());
    }
}
