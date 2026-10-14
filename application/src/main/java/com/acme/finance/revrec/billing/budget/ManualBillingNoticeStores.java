package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualBillingNoticeStores {
    private ManualBillingNoticeStores() {}

    public static ManualBillingNoticeStore newMemoryManualBillingNoticeStore() {
        return new MemoryManualBillingNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualBillingNoticeStore newCachedManualBillingNoticeStore(ManualBillingNoticeStore inner, int ttl, Clock clock) {
        return new CachedManualBillingNoticeStore(
                inner,
                Caches.<ManualBillingNotice>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ManualBillingNotice> findManualBillingNotices(ManualBillingNoticeStore store, ManualBillingNoticeQuery query) {
        return query.apply(store.list());
    }
}
