package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotAuditStores {
    private TaxLotAuditStores() {}

    public static TaxLotAuditStore newMemoryTaxLotAuditStore() {
        return new MemoryTaxLotAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotAuditStore newCachedTaxLotAuditStore(TaxLotAuditStore inner, int ttl, Clock clock) {
        return new CachedTaxLotAuditStore(inner, Caches.<TaxLotAudit>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<TaxLotAudit> findTaxLotAudits(TaxLotAuditStore store, TaxLotAuditQuery query) {
        return query.apply(store.list());
    }
}
