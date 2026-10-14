package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnSnapshotStores {
    private TaxReturnSnapshotStores() {}

    public static TaxReturnSnapshotStore newMemoryTaxReturnSnapshotStore() {
        return new MemoryTaxReturnSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnSnapshotStore newCachedTaxReturnSnapshotStore(TaxReturnSnapshotStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnSnapshotStore(inner, Caches.<TaxReturnSnapshot>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TaxReturnSnapshot> findTaxReturnSnapshots(TaxReturnSnapshotStore store, TaxReturnSnapshotQuery query) {
        return query.apply(store.list());
    }
}
