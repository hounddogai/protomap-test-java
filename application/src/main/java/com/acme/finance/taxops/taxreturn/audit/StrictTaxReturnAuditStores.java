package com.acme.finance.taxops.taxreturn.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictTaxReturnAuditStores {
    private StrictTaxReturnAuditStores() {}

    public static StrictTaxReturnAuditStore newMemoryStrictTaxReturnAuditStore() {
        return new MemoryStrictTaxReturnAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictTaxReturnAuditStore newCachedStrictTaxReturnAuditStore(StrictTaxReturnAuditStore inner, int ttl, Clock clock) {
        return new CachedStrictTaxReturnAuditStore(
                inner,
                Caches.<StrictTaxReturnAudit>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StrictTaxReturnAudit> findStrictTaxReturnAudits(StrictTaxReturnAuditStore store, StrictTaxReturnAuditQuery query) {
        return query.apply(store.list());
    }
}
