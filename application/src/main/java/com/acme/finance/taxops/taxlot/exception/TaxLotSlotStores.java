package com.acme.finance.taxops.taxlot.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotSlotStores {
    private TaxLotSlotStores() {}

    public static TaxLotSlotStore newMemoryTaxLotSlotStore() {
        return new MemoryTaxLotSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotSlotStore newCachedTaxLotSlotStore(TaxLotSlotStore inner, int ttl, Clock clock) {
        return new CachedTaxLotSlotStore(inner, Caches.<TaxLotSlot>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<TaxLotSlot> findTaxLotSlots(TaxLotSlotStore store, TaxLotSlotQuery query) {
        return query.apply(store.list());
    }
}
