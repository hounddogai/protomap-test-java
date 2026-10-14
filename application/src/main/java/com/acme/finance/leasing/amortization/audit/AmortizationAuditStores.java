package com.acme.finance.leasing.amortization.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationAuditStores {
    private AmortizationAuditStores() {}

    public static AmortizationAuditStore newMemoryAmortizationAuditStore() {
        return new MemoryAmortizationAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationAuditStore newCachedAmortizationAuditStore(AmortizationAuditStore inner, int ttl, Clock clock) {
        return new CachedAmortizationAuditStore(inner, Caches.<AmortizationAudit>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<AmortizationAudit> findAmortizationAudits(AmortizationAuditStore store, AmortizationAuditQuery query) {
        return query.apply(store.list());
    }
}
