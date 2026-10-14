package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceAuditStores {
    private StandalonePriceAuditStores() {}

    public static StandalonePriceAuditStore newMemoryStandalonePriceAuditStore() {
        return new MemoryStandalonePriceAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceAuditStore newCachedStandalonePriceAuditStore(StandalonePriceAuditStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceAuditStore(
                inner,
                Caches.<StandalonePriceAudit>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceAudit> findStandalonePriceAudits(StandalonePriceAuditStore store, StandalonePriceAuditQuery query) {
        return query.apply(store.list());
    }
}
