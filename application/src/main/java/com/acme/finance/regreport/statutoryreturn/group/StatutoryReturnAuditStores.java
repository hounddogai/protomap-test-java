package com.acme.finance.regreport.statutoryreturn.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnAuditStores {
    private StatutoryReturnAuditStores() {}

    public static StatutoryReturnAuditStore newMemoryStatutoryReturnAuditStore() {
        return new MemoryStatutoryReturnAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnAuditStore newCachedStatutoryReturnAuditStore(StatutoryReturnAuditStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnAuditStore(
                inner,
                Caches.<StatutoryReturnAudit>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnAudit> findStatutoryReturnAudits(StatutoryReturnAuditStore store, StatutoryReturnAuditQuery query) {
        return query.apply(store.list());
    }
}
