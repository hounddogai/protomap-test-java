package com.acme.finance.closeops.consolidation.consolidationrule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationRecordStores {
    private ConsolidationRecordStores() {}

    public static ConsolidationRecordStore newMemoryConsolidationRecordStore() {
        return new MemoryConsolidationRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationRecordStore newCachedConsolidationRecordStore(ConsolidationRecordStore inner, int ttl, Clock clock) {
        return new CachedConsolidationRecordStore(
                inner,
                Caches.<ConsolidationRecord>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationRecord> findConsolidationRecords(ConsolidationRecordStore store, ConsolidationRecordQuery query) {
        return query.apply(store.list());
    }
}
