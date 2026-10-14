package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingBundleStores {
    private WithholdingBundleStores() {}

    public static WithholdingBundleStore newMemoryWithholdingBundleStore() {
        return new MemoryWithholdingBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingBundleStore newCachedWithholdingBundleStore(WithholdingBundleStore inner, int ttl, Clock clock) {
        return new CachedWithholdingBundleStore(inner, Caches.<WithholdingBundle>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<WithholdingBundle> findWithholdingBundles(WithholdingBundleStore store, WithholdingBundleQuery query) {
        return query.apply(store.list());
    }
}
