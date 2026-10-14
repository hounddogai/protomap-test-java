package com.acme.finance.taxops.taxlot.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotEntryStores {
    private TaxLotEntryStores() {}

    public static TaxLotEntryStore newMemoryTaxLotEntryStore() {
        return new MemoryTaxLotEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotEntryStore newCachedTaxLotEntryStore(TaxLotEntryStore inner, int ttl, Clock clock) {
        return new CachedTaxLotEntryStore(inner, Caches.<TaxLotEntry>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TaxLotEntry> findTaxLotEntries(TaxLotEntryStore store, TaxLotEntryQuery query) {
        return query.apply(store.list());
    }
}
