package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotRecordStores {
    private TaxLotRecordStores() {}

    public static TaxLotRecordStore newMemoryTaxLotRecordStore() {
        return new MemoryTaxLotRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotRecordStore newCachedTaxLotRecordStore(TaxLotRecordStore inner, int ttl, Clock clock) {
        return new CachedTaxLotRecordStore(inner, Caches.<TaxLotRecord>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<TaxLotRecord> findTaxLotRecords(TaxLotRecordStore store, TaxLotRecordQuery query) {
        return query.apply(store.list());
    }
}
