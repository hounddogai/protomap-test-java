package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionAuditStores {
    private CashPositionAuditStores() {}

    public static CashPositionAuditStore newMemoryCashPositionAuditStore() {
        return new MemoryCashPositionAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionAuditStore newCachedCashPositionAuditStore(CashPositionAuditStore inner, int ttl, Clock clock) {
        return new CachedCashPositionAuditStore(inner, Caches.<CashPositionAudit>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CashPositionAudit> findCashPositionAudits(CashPositionAuditStore store, CashPositionAuditQuery query) {
        return query.apply(store.list());
    }
}
