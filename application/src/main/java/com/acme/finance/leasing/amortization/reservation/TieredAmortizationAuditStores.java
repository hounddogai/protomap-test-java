package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredAmortizationAuditStores {
    private TieredAmortizationAuditStores() {}

    public static TieredAmortizationAuditStore newMemoryTieredAmortizationAuditStore() {
        return new MemoryTieredAmortizationAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredAmortizationAuditStore newCachedTieredAmortizationAuditStore(TieredAmortizationAuditStore inner, int ttl, Clock clock) {
        return new CachedTieredAmortizationAuditStore(
                inner,
                Caches.<TieredAmortizationAudit>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<TieredAmortizationAudit> findTieredAmortizationAudits(TieredAmortizationAuditStore store, TieredAmortizationAuditQuery query) {
        return query.apply(store.list());
    }
}
