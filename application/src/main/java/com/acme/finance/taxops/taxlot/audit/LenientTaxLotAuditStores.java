package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientTaxLotAuditStores {
    private LenientTaxLotAuditStores() {}

    public static LenientTaxLotAuditStore newMemoryLenientTaxLotAuditStore() {
        return new MemoryLenientTaxLotAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientTaxLotAuditStore newCachedLenientTaxLotAuditStore(LenientTaxLotAuditStore inner, int ttl, Clock clock) {
        return new CachedLenientTaxLotAuditStore(inner, Caches.<LenientTaxLotAudit>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LenientTaxLotAudit> findLenientTaxLotAudits(LenientTaxLotAuditStore store, LenientTaxLotAuditQuery query) {
        return query.apply(store.list());
    }
}
