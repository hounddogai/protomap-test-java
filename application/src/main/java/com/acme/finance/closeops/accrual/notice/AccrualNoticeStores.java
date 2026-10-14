package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualNoticeStores {
    private AccrualNoticeStores() {}

    public static AccrualNoticeStore newMemoryAccrualNoticeStore() {
        return new MemoryAccrualNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualNoticeStore newCachedAccrualNoticeStore(AccrualNoticeStore inner, int ttl, Clock clock) {
        return new CachedAccrualNoticeStore(inner, Caches.<AccrualNotice>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AccrualNotice> findAccrualNotices(AccrualNoticeStore store, AccrualNoticeQuery query) {
        return query.apply(store.list());
    }
}
