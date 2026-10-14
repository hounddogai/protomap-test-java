package com.acme.finance.taxops.taxreturn.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyTaxReturnRecordStores {
    private LegacyTaxReturnRecordStores() {}

    public static LegacyTaxReturnRecordStore newMemoryLegacyTaxReturnRecordStore() {
        return new MemoryLegacyTaxReturnRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyTaxReturnRecordStore newCachedLegacyTaxReturnRecordStore(LegacyTaxReturnRecordStore inner, int ttl, Clock clock) {
        return new CachedLegacyTaxReturnRecordStore(
                inner,
                Caches.<LegacyTaxReturnRecord>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LegacyTaxReturnRecord> findLegacyTaxReturnRecords(LegacyTaxReturnRecordStore store, LegacyTaxReturnRecordQuery query) {
        return query.apply(store.list());
    }
}
