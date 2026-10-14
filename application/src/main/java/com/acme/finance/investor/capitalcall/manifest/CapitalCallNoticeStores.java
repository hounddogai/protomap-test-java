package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallNoticeStores {
    private CapitalCallNoticeStores() {}

    public static CapitalCallNoticeStore newMemoryCapitalCallNoticeStore() {
        return new MemoryCapitalCallNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallNoticeStore newCachedCapitalCallNoticeStore(CapitalCallNoticeStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallNoticeStore(inner, Caches.<CapitalCallNotice>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CapitalCallNotice> findCapitalCallNotices(CapitalCallNoticeStore store, CapitalCallNoticeQuery query) {
        return query.apply(store.list());
    }
}
