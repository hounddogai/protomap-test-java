package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredPlanVersionNoticeStores {
    private TieredPlanVersionNoticeStores() {}

    public static TieredPlanVersionNoticeStore newMemoryTieredPlanVersionNoticeStore() {
        return new MemoryTieredPlanVersionNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredPlanVersionNoticeStore newCachedTieredPlanVersionNoticeStore(TieredPlanVersionNoticeStore inner, int ttl, Clock clock) {
        return new CachedTieredPlanVersionNoticeStore(
                inner,
                Caches.<TieredPlanVersionNotice>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<TieredPlanVersionNotice> findTieredPlanVersionNotices(TieredPlanVersionNoticeStore store, TieredPlanVersionNoticeQuery query) {
        return query.apply(store.list());
    }
}
