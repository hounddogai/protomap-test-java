package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingCreditLineSlotStores {
    private PendingCreditLineSlotStores() {}

    public static PendingCreditLineSlotStore newMemoryPendingCreditLineSlotStore() {
        return new MemoryPendingCreditLineSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingCreditLineSlotStore newCachedPendingCreditLineSlotStore(PendingCreditLineSlotStore inner, int ttl, Clock clock) {
        return new CachedPendingCreditLineSlotStore(
                inner,
                Caches.<PendingCreditLineSlot>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PendingCreditLineSlot> findPendingCreditLineSlots(PendingCreditLineSlotStore store, PendingCreditLineSlotQuery query) {
        return query.apply(store.list());
    }
}
