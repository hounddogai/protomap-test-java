package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalValidationSegmentStores {
    private RegionalValidationSegmentStores() {}

    public static RegionalValidationSegmentStore newMemoryRegionalValidationSegmentStore() {
        return new MemoryRegionalValidationSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalValidationSegmentStore newCachedRegionalValidationSegmentStore(RegionalValidationSegmentStore inner, int ttl, Clock clock) {
        return new CachedRegionalValidationSegmentStore(
                inner,
                Caches.<RegionalValidationSegment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RegionalValidationSegment> findRegionalValidationSegments(RegionalValidationSegmentStore store, RegionalValidationSegmentQuery query) {
        return query.apply(store.list());
    }
}
