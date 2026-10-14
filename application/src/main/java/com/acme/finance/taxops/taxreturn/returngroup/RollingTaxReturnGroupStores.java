package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingTaxReturnGroupStores {
    private RollingTaxReturnGroupStores() {}

    public static RollingTaxReturnGroupStore newMemoryRollingTaxReturnGroupStore() {
        return new MemoryRollingTaxReturnGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingTaxReturnGroupStore newCachedRollingTaxReturnGroupStore(RollingTaxReturnGroupStore inner, int ttl, Clock clock) {
        return new CachedRollingTaxReturnGroupStore(
                inner,
                Caches.<RollingTaxReturnGroup>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RollingTaxReturnGroup> findRollingTaxReturnGroups(RollingTaxReturnGroupStore store, RollingTaxReturnGroupQuery query) {
        return query.apply(store.list());
    }
}
