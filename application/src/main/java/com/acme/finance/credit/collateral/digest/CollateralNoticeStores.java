package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralNoticeStores {
    private CollateralNoticeStores() {}

    public static CollateralNoticeStore newMemoryCollateralNoticeStore() {
        return new MemoryCollateralNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralNoticeStore newCachedCollateralNoticeStore(CollateralNoticeStore inner, int ttl, Clock clock) {
        return new CachedCollateralNoticeStore(inner, Caches.<CollateralNotice>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CollateralNotice> findCollateralNotices(CollateralNoticeStore store, CollateralNoticeQuery query) {
        return query.apply(store.list());
    }
}
