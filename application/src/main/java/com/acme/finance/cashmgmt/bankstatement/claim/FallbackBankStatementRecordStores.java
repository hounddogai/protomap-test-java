package com.acme.finance.cashmgmt.bankstatement.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackBankStatementRecordStores {
    private FallbackBankStatementRecordStores() {}

    public static FallbackBankStatementRecordStore newMemoryFallbackBankStatementRecordStore() {
        return new MemoryFallbackBankStatementRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackBankStatementRecordStore newCachedFallbackBankStatementRecordStore(FallbackBankStatementRecordStore inner, int ttl, Clock clock) {
        return new CachedFallbackBankStatementRecordStore(
                inner,
                Caches.<FallbackBankStatementRecord>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<FallbackBankStatementRecord> findFallbackBankStatementRecords(FallbackBankStatementRecordStore store, FallbackBankStatementRecordQuery query) {
        return query.apply(store.list());
    }
}
