package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledCollateralNoticeStores {
    private ScheduledCollateralNoticeStores() {}

    public static ScheduledCollateralNoticeStore newMemoryScheduledCollateralNoticeStore() {
        return new MemoryScheduledCollateralNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledCollateralNoticeStore newCachedScheduledCollateralNoticeStore(ScheduledCollateralNoticeStore inner, int ttl, Clock clock) {
        return new CachedScheduledCollateralNoticeStore(
                inner,
                Caches.<ScheduledCollateralNotice>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledCollateralNotice> findScheduledCollateralNotices(ScheduledCollateralNoticeStore store, ScheduledCollateralNoticeQuery query) {
        return query.apply(store.list());
    }
}
