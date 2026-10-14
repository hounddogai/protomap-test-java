package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolNoticeStores {
    private PoolNoticeStores() {}

    public static PoolNoticeStore newMemoryPoolNoticeStore() {
        return new MemoryPoolNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolNoticeStore newCachedPoolNoticeStore(PoolNoticeStore inner, int ttl, Clock clock) {
        return new CachedPoolNoticeStore(inner, Caches.<PoolNotice>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PoolNotice> findPoolNotices(PoolNoticeStore store, PoolNoticeQuery query) {
        return query.apply(store.list());
    }
}
