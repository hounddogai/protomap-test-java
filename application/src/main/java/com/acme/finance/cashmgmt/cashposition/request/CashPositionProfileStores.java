package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionProfileStores {
    private CashPositionProfileStores() {}

    public static CashPositionProfileStore newMemoryCashPositionProfileStore() {
        return new MemoryCashPositionProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionProfileStore newCachedCashPositionProfileStore(CashPositionProfileStore inner, int ttl, Clock clock) {
        return new CachedCashPositionProfileStore(
                inner,
                Caches.<CashPositionProfile>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CashPositionProfile> findCashPositionProfiles(CashPositionProfileStore store, CashPositionProfileQuery query) {
        return query.apply(store.list());
    }
}
