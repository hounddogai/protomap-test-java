package com.acme.finance.taxops.withholding.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalWithholdingSnapshotStores {
    private SeasonalWithholdingSnapshotStores() {}

    public static SeasonalWithholdingSnapshotStore newMemorySeasonalWithholdingSnapshotStore() {
        return new MemorySeasonalWithholdingSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalWithholdingSnapshotStore newCachedSeasonalWithholdingSnapshotStore(SeasonalWithholdingSnapshotStore inner, int ttl, Clock clock) {
        return new CachedSeasonalWithholdingSnapshotStore(
                inner,
                Caches.<SeasonalWithholdingSnapshot>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalWithholdingSnapshot> findSeasonalWithholdingSnapshots(SeasonalWithholdingSnapshotStore store, SeasonalWithholdingSnapshotQuery query) {
        return query.apply(store.list());
    }
}
