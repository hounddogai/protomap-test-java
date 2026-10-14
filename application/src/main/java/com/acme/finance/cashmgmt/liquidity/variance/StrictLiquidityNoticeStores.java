package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictLiquidityNoticeStores {
    private StrictLiquidityNoticeStores() {}

    public static StrictLiquidityNoticeStore newMemoryStrictLiquidityNoticeStore() {
        return new MemoryStrictLiquidityNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictLiquidityNoticeStore newCachedStrictLiquidityNoticeStore(StrictLiquidityNoticeStore inner, int ttl, Clock clock) {
        return new CachedStrictLiquidityNoticeStore(
                inner,
                Caches.<StrictLiquidityNotice>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<StrictLiquidityNotice> findStrictLiquidityNotices(StrictLiquidityNoticeStore store, StrictLiquidityNoticeQuery query) {
        return query.apply(store.list());
    }
}
