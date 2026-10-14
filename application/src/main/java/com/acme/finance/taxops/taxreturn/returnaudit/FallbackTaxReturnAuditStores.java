package com.acme.finance.taxops.taxreturn.returnaudit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackTaxReturnAuditStores {
    private FallbackTaxReturnAuditStores() {}

    public static FallbackTaxReturnAuditStore newMemoryFallbackTaxReturnAuditStore() {
        return new MemoryFallbackTaxReturnAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackTaxReturnAuditStore newCachedFallbackTaxReturnAuditStore(FallbackTaxReturnAuditStore inner, int ttl, Clock clock) {
        return new CachedFallbackTaxReturnAuditStore(
                inner,
                Caches.<FallbackTaxReturnAudit>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackTaxReturnAudit> findFallbackTaxReturnAudits(FallbackTaxReturnAuditStore store, FallbackTaxReturnAuditQuery query) {
        return query.apply(store.list());
    }
}
