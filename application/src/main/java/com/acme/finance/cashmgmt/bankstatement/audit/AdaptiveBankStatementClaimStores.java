package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveBankStatementClaimStores {
    private AdaptiveBankStatementClaimStores() {}

    public static AdaptiveBankStatementClaimStore newMemoryAdaptiveBankStatementClaimStore() {
        return new MemoryAdaptiveBankStatementClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveBankStatementClaimStore newCachedAdaptiveBankStatementClaimStore(AdaptiveBankStatementClaimStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveBankStatementClaimStore(
                inner,
                Caches.<AdaptiveBankStatementClaim>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveBankStatementClaim> findAdaptiveBankStatementClaims(AdaptiveBankStatementClaimStore store, AdaptiveBankStatementClaimQuery query) {
        return query.apply(store.list());
    }
}
