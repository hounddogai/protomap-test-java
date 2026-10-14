package com.acme.finance.closeops.accrual.accrualledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalAccrualAssignmentStores {
    private SeasonalAccrualAssignmentStores() {}

    public static SeasonalAccrualAssignmentStore newMemorySeasonalAccrualAssignmentStore() {
        return new MemorySeasonalAccrualAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalAccrualAssignmentStore newCachedSeasonalAccrualAssignmentStore(SeasonalAccrualAssignmentStore inner, int ttl, Clock clock) {
        return new CachedSeasonalAccrualAssignmentStore(
                inner,
                Caches.<SeasonalAccrualAssignment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalAccrualAssignment> findSeasonalAccrualAssignments(SeasonalAccrualAssignmentStore store, SeasonalAccrualAssignmentQuery query) {
        return query.apply(store.list());
    }
}
