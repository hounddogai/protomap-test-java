package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedLiquidityAgreementStores {
    private CappedLiquidityAgreementStores() {}

    public static CappedLiquidityAgreementStore newMemoryCappedLiquidityAgreementStore() {
        return new MemoryCappedLiquidityAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedLiquidityAgreementStore newCachedCappedLiquidityAgreementStore(CappedLiquidityAgreementStore inner, int ttl, Clock clock) {
        return new CachedCappedLiquidityAgreementStore(
                inner,
                Caches.<CappedLiquidityAgreement>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CappedLiquidityAgreement> findCappedLiquidityAgreements(CappedLiquidityAgreementStore store, CappedLiquidityAgreementQuery query) {
        return query.apply(store.list());
    }
}
