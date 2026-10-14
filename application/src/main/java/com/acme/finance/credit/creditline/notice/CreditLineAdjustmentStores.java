package com.acme.finance.credit.creditline.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineAdjustmentStores {
    private CreditLineAdjustmentStores() {}

    public static CreditLineAdjustmentStore newMemoryCreditLineAdjustmentStore() {
        return new MemoryCreditLineAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineAdjustmentStore newCachedCreditLineAdjustmentStore(CreditLineAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedCreditLineAdjustmentStore(
                inner,
                Caches.<CreditLineAdjustment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CreditLineAdjustment> findCreditLineAdjustments(CreditLineAdjustmentStore store, CreditLineAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
