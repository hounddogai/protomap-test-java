package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationRecordStores {
    private EliminationRecordStores() {}

    public static EliminationRecordStore newMemoryEliminationRecordStore() {
        return new MemoryEliminationRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationRecordStore newCachedEliminationRecordStore(EliminationRecordStore inner, int ttl, Clock clock) {
        return new CachedEliminationRecordStore(inner, Caches.<EliminationRecord>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<EliminationRecord> findEliminationRecords(EliminationRecordStore store, EliminationRecordQuery query) {
        return query.apply(store.list());
    }
}
