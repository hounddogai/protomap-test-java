package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineGroupStores {
    private CreditLineGroupStores() {}

    public static CreditLineGroupStore newMemoryCreditLineGroupStore() {
        return new MemoryCreditLineGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineGroupStore newCachedCreditLineGroupStore(CreditLineGroupStore inner, int ttl, Clock clock) {
        return new CachedCreditLineGroupStore(inner, Caches.<CreditLineGroup>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CreditLineGroup> findCreditLineGroups(CreditLineGroupStore store, CreditLineGroupQuery query) {
        return query.apply(store.list());
    }
}
