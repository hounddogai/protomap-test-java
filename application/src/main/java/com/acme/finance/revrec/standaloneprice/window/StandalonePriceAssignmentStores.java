package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceAssignmentStores {
    private StandalonePriceAssignmentStores() {}

    public static StandalonePriceAssignmentStore newMemoryStandalonePriceAssignmentStore() {
        return new MemoryStandalonePriceAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceAssignmentStore newCachedStandalonePriceAssignmentStore(StandalonePriceAssignmentStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceAssignmentStore(
                inner,
                Caches.<StandalonePriceAssignment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceAssignment> findStandalonePriceAssignments(StandalonePriceAssignmentStore store, StandalonePriceAssignmentQuery query) {
        return query.apply(store.list());
    }
}
