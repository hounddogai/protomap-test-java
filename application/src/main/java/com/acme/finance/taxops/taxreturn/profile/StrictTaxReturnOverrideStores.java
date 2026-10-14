package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictTaxReturnOverrideStores {
    private StrictTaxReturnOverrideStores() {}

    public static StrictTaxReturnOverrideStore newMemoryStrictTaxReturnOverrideStore() {
        return new MemoryStrictTaxReturnOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictTaxReturnOverrideStore newCachedStrictTaxReturnOverrideStore(StrictTaxReturnOverrideStore inner, int ttl, Clock clock) {
        return new CachedStrictTaxReturnOverrideStore(
                inner,
                Caches.<StrictTaxReturnOverride>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StrictTaxReturnOverride> findStrictTaxReturnOverrides(StrictTaxReturnOverrideStore store, StrictTaxReturnOverrideQuery query) {
        return query.apply(store.list());
    }
}
