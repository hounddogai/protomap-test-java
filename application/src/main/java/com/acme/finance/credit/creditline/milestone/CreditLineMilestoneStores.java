package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineMilestoneStores {
    private CreditLineMilestoneStores() {}

    public static CreditLineMilestoneStore newMemoryCreditLineMilestoneStore() {
        return new MemoryCreditLineMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineMilestoneStore newCachedCreditLineMilestoneStore(CreditLineMilestoneStore inner, int ttl, Clock clock) {
        return new CachedCreditLineMilestoneStore(
                inner,
                Caches.<CreditLineMilestone>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CreditLineMilestone> findCreditLineMilestones(CreditLineMilestoneStore store, CreditLineMilestoneQuery query) {
        return query.apply(store.list());
    }
}
