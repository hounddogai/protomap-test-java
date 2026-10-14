package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedLiquidityNoticeStores {
    private BatchedLiquidityNoticeStores() {}

    public static BatchedLiquidityNoticeStore newMemoryBatchedLiquidityNoticeStore() {
        return new MemoryBatchedLiquidityNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedLiquidityNoticeStore newCachedBatchedLiquidityNoticeStore(BatchedLiquidityNoticeStore inner, int ttl, Clock clock) {
        return new CachedBatchedLiquidityNoticeStore(
                inner,
                Caches.<BatchedLiquidityNotice>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<BatchedLiquidityNotice> findBatchedLiquidityNotices(BatchedLiquidityNoticeStore store, BatchedLiquidityNoticeQuery query) {
        return query.apply(store.list());
    }
}
