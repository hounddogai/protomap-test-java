package com.acme.finance.fpna.allocation.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyAllocationRecordStores {
    private LegacyAllocationRecordStores() {}

    public static LegacyAllocationRecordStore newMemoryLegacyAllocationRecordStore() {
        return new MemoryLegacyAllocationRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyAllocationRecordStore newCachedLegacyAllocationRecordStore(LegacyAllocationRecordStore inner, int ttl, Clock clock) {
        return new CachedLegacyAllocationRecordStore(
                inner,
                Caches.<LegacyAllocationRecord>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LegacyAllocationRecord> findLegacyAllocationRecords(LegacyAllocationRecordStore store, LegacyAllocationRecordQuery query) {
        return query.apply(store.list());
    }
}
