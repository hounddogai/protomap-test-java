package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityAgreementStores {
    private LiquidityAgreementStores() {}

    public static LiquidityAgreementStore newMemoryLiquidityAgreementStore() {
        return new MemoryLiquidityAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityAgreementStore newCachedLiquidityAgreementStore(LiquidityAgreementStore inner, int ttl, Clock clock) {
        return new CachedLiquidityAgreementStore(inner, Caches.<LiquidityAgreement>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LiquidityAgreement> findLiquidityAgreements(LiquidityAgreementStore store, LiquidityAgreementQuery query) {
        return query.apply(store.list());
    }
}
