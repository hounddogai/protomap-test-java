package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineAuditStores {
    private CreditLineAuditStores() {}

    public static CreditLineAuditStore newMemoryCreditLineAuditStore() {
        return new MemoryCreditLineAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineAuditStore newCachedCreditLineAuditStore(CreditLineAuditStore inner, int ttl, Clock clock) {
        return new CachedCreditLineAuditStore(inner, Caches.<CreditLineAudit>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CreditLineAudit> findCreditLineAudits(CreditLineAuditStore store, CreditLineAuditQuery query) {
        return query.apply(store.list());
    }
}
