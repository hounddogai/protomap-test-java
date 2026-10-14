package com.acme.finance.leasing.lease.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseNoticeStores {
    private LeaseNoticeStores() {}

    public static LeaseNoticeStore newMemoryLeaseNoticeStore() {
        return new MemoryLeaseNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseNoticeStore newCachedLeaseNoticeStore(LeaseNoticeStore inner, int ttl, Clock clock) {
        return new CachedLeaseNoticeStore(inner, Caches.<LeaseNotice>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LeaseNotice> findLeaseNotices(LeaseNoticeStore store, LeaseNoticeQuery query) {
        return query.apply(store.list());
    }
}
