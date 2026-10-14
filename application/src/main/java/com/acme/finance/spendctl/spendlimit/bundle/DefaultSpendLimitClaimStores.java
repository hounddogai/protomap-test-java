package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultSpendLimitClaimStores {
    private DefaultSpendLimitClaimStores() {}

    public static DefaultSpendLimitClaimStore newMemoryDefaultSpendLimitClaimStore() {
        return new MemoryDefaultSpendLimitClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultSpendLimitClaimStore newCachedDefaultSpendLimitClaimStore(DefaultSpendLimitClaimStore inner, int ttl, Clock clock) {
        return new CachedDefaultSpendLimitClaimStore(
                inner,
                Caches.<DefaultSpendLimitClaim>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<DefaultSpendLimitClaim> findDefaultSpendLimitClaims(DefaultSpendLimitClaimStore store, DefaultSpendLimitClaimQuery query) {
        return query.apply(store.list());
    }
}
