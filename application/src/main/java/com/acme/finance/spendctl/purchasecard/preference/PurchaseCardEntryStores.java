package com.acme.finance.spendctl.purchasecard.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardEntryStores {
    private PurchaseCardEntryStores() {}

    public static PurchaseCardEntryStore newMemoryPurchaseCardEntryStore() {
        return new MemoryPurchaseCardEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardEntryStore newCachedPurchaseCardEntryStore(PurchaseCardEntryStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardEntryStore(inner, Caches.<PurchaseCardEntry>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PurchaseCardEntry> findPurchaseCardEntries(PurchaseCardEntryStore store, PurchaseCardEntryQuery query) {
        return query.apply(store.list());
    }
}
