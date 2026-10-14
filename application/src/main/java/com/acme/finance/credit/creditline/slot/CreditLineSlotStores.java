package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineSlotStores {
    private CreditLineSlotStores() {}

    public static CreditLineSlotStore newMemoryCreditLineSlotStore() {
        return new MemoryCreditLineSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineSlotStore newCachedCreditLineSlotStore(CreditLineSlotStore inner, int ttl, Clock clock) {
        return new CachedCreditLineSlotStore(inner, Caches.<CreditLineSlot>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CreditLineSlot> findCreditLineSlots(CreditLineSlotStore store, CreditLineSlotQuery query) {
        return query.apply(store.list());
    }
}
