package com.acme.finance.credit.creditline.linegroup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientCreditLineGroupStores {
    private LenientCreditLineGroupStores() {}

    public static LenientCreditLineGroupStore newMemoryLenientCreditLineGroupStore() {
        return new MemoryLenientCreditLineGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientCreditLineGroupStore newCachedLenientCreditLineGroupStore(LenientCreditLineGroupStore inner, int ttl, Clock clock) {
        return new CachedLenientCreditLineGroupStore(
                inner,
                Caches.<LenientCreditLineGroup>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LenientCreditLineGroup> findLenientCreditLineGroups(LenientCreditLineGroupStore store, LenientCreditLineGroupQuery query) {
        return query.apply(store.list());
    }
}
