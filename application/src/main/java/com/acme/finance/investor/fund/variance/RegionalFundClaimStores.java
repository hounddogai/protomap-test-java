package com.acme.finance.investor.fund.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalFundClaimStores {
    private RegionalFundClaimStores() {}

    public static RegionalFundClaimStore newMemoryRegionalFundClaimStore() {
        return new MemoryRegionalFundClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalFundClaimStore newCachedRegionalFundClaimStore(RegionalFundClaimStore inner, int ttl, Clock clock) {
        return new CachedRegionalFundClaimStore(inner, Caches.<RegionalFundClaim>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RegionalFundClaim> findRegionalFundClaims(RegionalFundClaimStore store, RegionalFundClaimQuery query) {
        return query.apply(store.list());
    }
}
