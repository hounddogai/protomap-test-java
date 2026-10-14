package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptScheduleStores {
    private ReceiptScheduleStores() {}

    public static ReceiptScheduleStore newMemoryReceiptScheduleStore() {
        return new MemoryReceiptScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptScheduleStore newCachedReceiptScheduleStore(ReceiptScheduleStore inner, int ttl, Clock clock) {
        return new CachedReceiptScheduleStore(inner, Caches.<ReceiptSchedule>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ReceiptSchedule> findReceiptSchedules(ReceiptScheduleStore store, ReceiptScheduleQuery query) {
        return query.apply(store.list());
    }
}
