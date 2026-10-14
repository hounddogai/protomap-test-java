package com.acme.finance.credit.creditline.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineOverrideStores {
    private CreditLineOverrideStores() {}

    public static CreditLineOverrideStore newMemoryCreditLineOverrideStore() {
        return new MemoryCreditLineOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineOverrideStore newCachedCreditLineOverrideStore(CreditLineOverrideStore inner, int ttl, Clock clock) {
        return new CachedCreditLineOverrideStore(inner, Caches.<CreditLineOverride>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CreditLineOverride> findCreditLineOverrides(CreditLineOverrideStore store, CreditLineOverrideQuery query) {
        return query.apply(store.list());
    }
}
