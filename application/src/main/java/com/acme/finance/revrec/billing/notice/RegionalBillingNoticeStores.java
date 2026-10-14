package com.acme.finance.revrec.billing.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalBillingNoticeStores {
    private RegionalBillingNoticeStores() {}

    public static RegionalBillingNoticeStore newMemoryRegionalBillingNoticeStore() {
        return new MemoryRegionalBillingNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalBillingNoticeStore newCachedRegionalBillingNoticeStore(RegionalBillingNoticeStore inner, int ttl, Clock clock) {
        return new CachedRegionalBillingNoticeStore(
                inner,
                Caches.<RegionalBillingNotice>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RegionalBillingNotice> findRegionalBillingNotices(RegionalBillingNoticeStore store, RegionalBillingNoticeQuery query) {
        return query.apply(store.list());
    }
}
