package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptNoticeStores {
    private ReceiptNoticeStores() {}

    public static ReceiptNoticeStore newMemoryReceiptNoticeStore() {
        return new MemoryReceiptNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptNoticeStore newCachedReceiptNoticeStore(ReceiptNoticeStore inner, int ttl, Clock clock) {
        return new CachedReceiptNoticeStore(inner, Caches.<ReceiptNotice>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ReceiptNotice> findReceiptNotices(ReceiptNoticeStore store, ReceiptNoticeQuery query) {
        return query.apply(store.list());
    }
}
