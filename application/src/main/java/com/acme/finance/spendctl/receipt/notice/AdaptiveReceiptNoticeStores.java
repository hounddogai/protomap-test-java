package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveReceiptNoticeStores {
    private AdaptiveReceiptNoticeStores() {}

    public static AdaptiveReceiptNoticeStore newMemoryAdaptiveReceiptNoticeStore() {
        return new MemoryAdaptiveReceiptNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveReceiptNoticeStore newCachedAdaptiveReceiptNoticeStore(AdaptiveReceiptNoticeStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveReceiptNoticeStore(
                inner,
                Caches.<AdaptiveReceiptNotice>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveReceiptNotice> findAdaptiveReceiptNotices(AdaptiveReceiptNoticeStore store, AdaptiveReceiptNoticeQuery query) {
        return query.apply(store.list());
    }
}
