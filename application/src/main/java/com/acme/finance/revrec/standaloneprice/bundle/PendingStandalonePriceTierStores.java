package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingStandalonePriceTierStores {
    private PendingStandalonePriceTierStores() {}

    public static PendingStandalonePriceTierStore newMemoryPendingStandalonePriceTierStore() {
        return new MemoryPendingStandalonePriceTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingStandalonePriceTierStore newCachedPendingStandalonePriceTierStore(PendingStandalonePriceTierStore inner, int ttl, Clock clock) {
        return new CachedPendingStandalonePriceTierStore(
                inner,
                Caches.<PendingStandalonePriceTier>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingStandalonePriceTier> findPendingStandalonePriceTiers(PendingStandalonePriceTierStore store, PendingStandalonePriceTierQuery query) {
        return query.apply(store.list());
    }
}
