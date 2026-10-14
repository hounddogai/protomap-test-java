package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationRecordStores {
    private AmortizationRecordStores() {}

    public static AmortizationRecordStore newMemoryAmortizationRecordStore() {
        return new MemoryAmortizationRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationRecordStore newCachedAmortizationRecordStore(AmortizationRecordStore inner, int ttl, Clock clock) {
        return new CachedAmortizationRecordStore(inner, Caches.<AmortizationRecord>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AmortizationRecord> findAmortizationRecords(AmortizationRecordStore store, AmortizationRecordQuery query) {
        return query.apply(store.list());
    }
}
