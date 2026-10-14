package com.acme.finance.revrec.contract.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackContractRecordStores {
    private FallbackContractRecordStores() {}

    public static FallbackContractRecordStore newMemoryFallbackContractRecordStore() {
        return new MemoryFallbackContractRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackContractRecordStore newCachedFallbackContractRecordStore(FallbackContractRecordStore inner, int ttl, Clock clock) {
        return new CachedFallbackContractRecordStore(
                inner,
                Caches.<FallbackContractRecord>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<FallbackContractRecord> findFallbackContractRecords(FallbackContractRecordStore store, FallbackContractRecordQuery query) {
        return query.apply(store.list());
    }
}
