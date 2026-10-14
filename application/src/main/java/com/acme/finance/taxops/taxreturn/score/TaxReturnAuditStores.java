package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnAuditStores {
    private TaxReturnAuditStores() {}

    public static TaxReturnAuditStore newMemoryTaxReturnAuditStore() {
        return new MemoryTaxReturnAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnAuditStore newCachedTaxReturnAuditStore(TaxReturnAuditStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnAuditStore(inner, Caches.<TaxReturnAudit>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TaxReturnAudit> findTaxReturnAudits(TaxReturnAuditStore store, TaxReturnAuditQuery query) {
        return query.apply(store.list());
    }
}
