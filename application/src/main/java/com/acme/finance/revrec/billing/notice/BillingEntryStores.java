package com.acme.finance.revrec.billing.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingEntryStores {
    private BillingEntryStores() {}

    public static BillingEntryStore newMemoryBillingEntryStore() {
        return new MemoryBillingEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingEntryStore newCachedBillingEntryStore(BillingEntryStore inner, int ttl, Clock clock) {
        return new CachedBillingEntryStore(inner, Caches.<BillingEntry>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<BillingEntry> findBillingEntries(BillingEntryStore store, BillingEntryQuery query) {
        return query.apply(store.list());
    }
}
