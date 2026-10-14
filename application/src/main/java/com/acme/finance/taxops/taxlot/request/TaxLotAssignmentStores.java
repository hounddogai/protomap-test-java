package com.acme.finance.taxops.taxlot.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotAssignmentStores {
    private TaxLotAssignmentStores() {}

    public static TaxLotAssignmentStore newMemoryTaxLotAssignmentStore() {
        return new MemoryTaxLotAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotAssignmentStore newCachedTaxLotAssignmentStore(TaxLotAssignmentStore inner, int ttl, Clock clock) {
        return new CachedTaxLotAssignmentStore(inner, Caches.<TaxLotAssignment>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<TaxLotAssignment> findTaxLotAssignments(TaxLotAssignmentStore store, TaxLotAssignmentQuery query) {
        return query.apply(store.list());
    }
}
