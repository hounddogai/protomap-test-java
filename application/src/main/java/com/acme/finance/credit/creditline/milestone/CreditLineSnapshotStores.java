package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineSnapshotStores {
    private CreditLineSnapshotStores() {}

    public static CreditLineSnapshotStore newMemoryCreditLineSnapshotStore() {
        return new MemoryCreditLineSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineSnapshotStore newCachedCreditLineSnapshotStore(CreditLineSnapshotStore inner, int ttl, Clock clock) {
        return new CachedCreditLineSnapshotStore(inner, Caches.<CreditLineSnapshot>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CreditLineSnapshot> findCreditLineSnapshots(CreditLineSnapshotStore store, CreditLineSnapshotQuery query) {
        return query.apply(store.list());
    }
}
