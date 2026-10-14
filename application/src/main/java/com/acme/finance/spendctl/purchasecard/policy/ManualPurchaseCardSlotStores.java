package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualPurchaseCardSlotStores {
    private ManualPurchaseCardSlotStores() {}

    public static ManualPurchaseCardSlotStore newMemoryManualPurchaseCardSlotStore() {
        return new MemoryManualPurchaseCardSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualPurchaseCardSlotStore newCachedManualPurchaseCardSlotStore(ManualPurchaseCardSlotStore inner, int ttl, Clock clock) {
        return new CachedManualPurchaseCardSlotStore(
                inner,
                Caches.<ManualPurchaseCardSlot>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ManualPurchaseCardSlot> findManualPurchaseCardSlots(ManualPurchaseCardSlotStore store, ManualPurchaseCardSlotQuery query) {
        return query.apply(store.list());
    }
}
