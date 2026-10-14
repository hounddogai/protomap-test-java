package com.acme.finance.leasing.renewal.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalNoticeStores {
    private RenewalNoticeStores() {}

    public static RenewalNoticeStore newMemoryRenewalNoticeStore() {
        return new MemoryRenewalNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalNoticeStore newCachedRenewalNoticeStore(RenewalNoticeStore inner, int ttl, Clock clock) {
        return new CachedRenewalNoticeStore(inner, Caches.<RenewalNotice>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RenewalNotice> findRenewalNotices(RenewalNoticeStore store, RenewalNoticeQuery query) {
        return query.apply(store.list());
    }
}
