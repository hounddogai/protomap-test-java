package com.acme.finance.revrec.standaloneprice.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualStandalonePriceTierStores {
    private ManualStandalonePriceTierStores() {}

    public static ManualStandalonePriceTierStore newMemoryManualStandalonePriceTierStore() {
        return new MemoryManualStandalonePriceTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualStandalonePriceTierStore newCachedManualStandalonePriceTierStore(ManualStandalonePriceTierStore inner, int ttl, Clock clock) {
        return new CachedManualStandalonePriceTierStore(
                inner,
                Caches.<ManualStandalonePriceTier>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ManualStandalonePriceTier> findManualStandalonePriceTiers(ManualStandalonePriceTierStore store, ManualStandalonePriceTierQuery query) {
        return query.apply(store.list());
    }
}
