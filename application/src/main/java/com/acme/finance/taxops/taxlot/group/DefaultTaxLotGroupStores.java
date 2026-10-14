package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultTaxLotGroupStores {
    private DefaultTaxLotGroupStores() {}

    public static DefaultTaxLotGroupStore newMemoryDefaultTaxLotGroupStore() {
        return new MemoryDefaultTaxLotGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultTaxLotGroupStore newCachedDefaultTaxLotGroupStore(DefaultTaxLotGroupStore inner, int ttl, Clock clock) {
        return new CachedDefaultTaxLotGroupStore(inner, Caches.<DefaultTaxLotGroup>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<DefaultTaxLotGroup> findDefaultTaxLotGroups(DefaultTaxLotGroupStore store, DefaultTaxLotGroupQuery query) {
        return query.apply(store.list());
    }
}
