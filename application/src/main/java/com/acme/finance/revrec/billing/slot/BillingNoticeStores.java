package com.acme.finance.revrec.billing.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingNoticeStores {
    private BillingNoticeStores() {}

    public static BillingNoticeStore newMemoryBillingNoticeStore() {
        return new MemoryBillingNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingNoticeStore newCachedBillingNoticeStore(BillingNoticeStore inner, int ttl, Clock clock) {
        return new CachedBillingNoticeStore(inner, Caches.<BillingNotice>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<BillingNotice> findBillingNotices(BillingNoticeStore store, BillingNoticeQuery query) {
        return query.apply(store.list());
    }
}
