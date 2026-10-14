package com.acme.finance.taxops.withholding.withholdingbundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedWithholdingBundleStores {
    private CappedWithholdingBundleStores() {}

    public static CappedWithholdingBundleStore newMemoryCappedWithholdingBundleStore() {
        return new MemoryCappedWithholdingBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedWithholdingBundleStore newCachedCappedWithholdingBundleStore(CappedWithholdingBundleStore inner, int ttl, Clock clock) {
        return new CachedCappedWithholdingBundleStore(
                inner,
                Caches.<CappedWithholdingBundle>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CappedWithholdingBundle> findCappedWithholdingBundles(CappedWithholdingBundleStore store, CappedWithholdingBundleQuery query) {
        return query.apply(store.list());
    }
}
