package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedDeferralTemplateStores {
    private CappedDeferralTemplateStores() {}

    public static CappedDeferralTemplateStore newMemoryCappedDeferralTemplateStore() {
        return new MemoryCappedDeferralTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedDeferralTemplateStore newCachedCappedDeferralTemplateStore(CappedDeferralTemplateStore inner, int ttl, Clock clock) {
        return new CachedCappedDeferralTemplateStore(
                inner,
                Caches.<CappedDeferralTemplate>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CappedDeferralTemplate> findCappedDeferralTemplates(CappedDeferralTemplateStore store, CappedDeferralTemplateQuery query) {
        return query.apply(store.list());
    }
}
