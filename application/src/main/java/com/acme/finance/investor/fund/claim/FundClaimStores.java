package com.acme.finance.investor.fund.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundClaimStores {
    private FundClaimStores() {}

    public static FundClaimStore newMemoryFundClaimStore() {
        return new MemoryFundClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundClaimStore newCachedFundClaimStore(FundClaimStore inner, int ttl, Clock clock) {
        return new CachedFundClaimStore(inner, Caches.<FundClaim>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<FundClaim> findFundClaims(FundClaimStore store, FundClaimQuery query) {
        return query.apply(store.list());
    }
}
