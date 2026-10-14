package com.acme.finance.cashmgmt.sweep.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepNoticeStores {
    private SweepNoticeStores() {}

    public static SweepNoticeStore newMemorySweepNoticeStore() {
        return new MemorySweepNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepNoticeStore newCachedSweepNoticeStore(SweepNoticeStore inner, int ttl, Clock clock) {
        return new CachedSweepNoticeStore(inner, Caches.<SweepNotice>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<SweepNotice> findSweepNotices(SweepNoticeStore store, SweepNoticeQuery query) {
        return query.apply(store.list());
    }
}
