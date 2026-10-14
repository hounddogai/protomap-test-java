package com.acme.finance.spendctl.purchasecard.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardNoticeStores {
    private PurchaseCardNoticeStores() {}

    public static PurchaseCardNoticeStore newMemoryPurchaseCardNoticeStore() {
        return new MemoryPurchaseCardNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardNoticeStore newCachedPurchaseCardNoticeStore(PurchaseCardNoticeStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardNoticeStore(inner, Caches.<PurchaseCardNotice>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<PurchaseCardNotice> findPurchaseCardNotices(PurchaseCardNoticeStore store, PurchaseCardNoticeQuery query) {
        return query.apply(store.list());
    }
}
