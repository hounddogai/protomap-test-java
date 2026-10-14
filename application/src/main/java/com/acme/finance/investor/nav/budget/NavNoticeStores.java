package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavNoticeStores {
    private NavNoticeStores() {}

    public static NavNoticeStore newMemoryNavNoticeStore() {
        return new MemoryNavNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavNoticeStore newCachedNavNoticeStore(NavNoticeStore inner, int ttl, Clock clock) {
        return new CachedNavNoticeStore(inner, Caches.<NavNotice>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<NavNotice> findNavNotices(NavNoticeStore store, NavNoticeQuery query) {
        return query.apply(store.list());
    }
}
