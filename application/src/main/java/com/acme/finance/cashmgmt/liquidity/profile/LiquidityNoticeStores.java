package com.acme.finance.cashmgmt.liquidity.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityNoticeStores {
    private LiquidityNoticeStores() {}

    public static LiquidityNoticeStore newMemoryLiquidityNoticeStore() {
        return new MemoryLiquidityNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityNoticeStore newCachedLiquidityNoticeStore(LiquidityNoticeStore inner, int ttl, Clock clock) {
        return new CachedLiquidityNoticeStore(inner, Caches.<LiquidityNotice>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<LiquidityNotice> findLiquidityNotices(LiquidityNoticeStore store, LiquidityNoticeQuery query) {
        return query.apply(store.list());
    }
}
