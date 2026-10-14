package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardSlotStores {
    private PurchaseCardSlotStores() {}

    public static PurchaseCardSlotStore newMemoryPurchaseCardSlotStore() {
        return new MemoryPurchaseCardSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardSlotStore newCachedPurchaseCardSlotStore(PurchaseCardSlotStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardSlotStore(inner, Caches.<PurchaseCardSlot>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PurchaseCardSlot> findPurchaseCardSlots(PurchaseCardSlotStore store, PurchaseCardSlotQuery query) {
        return query.apply(store.list());
    }
}
