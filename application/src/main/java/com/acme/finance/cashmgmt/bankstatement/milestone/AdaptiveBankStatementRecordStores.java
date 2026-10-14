package com.acme.finance.cashmgmt.bankstatement.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveBankStatementRecordStores {
    private AdaptiveBankStatementRecordStores() {}

    public static AdaptiveBankStatementRecordStore newMemoryAdaptiveBankStatementRecordStore() {
        return new MemoryAdaptiveBankStatementRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveBankStatementRecordStore newCachedAdaptiveBankStatementRecordStore(AdaptiveBankStatementRecordStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveBankStatementRecordStore(
                inner,
                Caches.<AdaptiveBankStatementRecord>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveBankStatementRecord> findAdaptiveBankStatementRecords(AdaptiveBankStatementRecordStore store, AdaptiveBankStatementRecordQuery query) {
        return query.apply(store.list());
    }
}
