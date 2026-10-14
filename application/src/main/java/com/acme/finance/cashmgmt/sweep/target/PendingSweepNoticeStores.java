package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingSweepNoticeStores {
    private PendingSweepNoticeStores() {}

    public static PendingSweepNoticeStore newMemoryPendingSweepNoticeStore() {
        return new MemoryPendingSweepNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingSweepNoticeStore newCachedPendingSweepNoticeStore(PendingSweepNoticeStore inner, int ttl, Clock clock) {
        return new CachedPendingSweepNoticeStore(inner, Caches.<PendingSweepNotice>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PendingSweepNotice> findPendingSweepNotices(PendingSweepNoticeStore store, PendingSweepNoticeQuery query) {
        return query.apply(store.list());
    }
}
