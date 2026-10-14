package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictBillingNoticeStores {
    private StrictBillingNoticeStores() {}

    public static StrictBillingNoticeStore newMemoryStrictBillingNoticeStore() {
        return new MemoryStrictBillingNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictBillingNoticeStore newCachedStrictBillingNoticeStore(StrictBillingNoticeStore inner, int ttl, Clock clock) {
        return new CachedStrictBillingNoticeStore(
                inner,
                Caches.<StrictBillingNotice>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StrictBillingNotice> findStrictBillingNotices(StrictBillingNoticeStore store, StrictBillingNoticeQuery query) {
        return query.apply(store.list());
    }
}
