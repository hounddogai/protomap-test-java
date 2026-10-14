package com.acme.finance.spendctl.spendlimit.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitAuditStores {
    private SpendLimitAuditStores() {}

    public static SpendLimitAuditStore newMemorySpendLimitAuditStore() {
        return new MemorySpendLimitAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitAuditStore newCachedSpendLimitAuditStore(SpendLimitAuditStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitAuditStore(inner, Caches.<SpendLimitAudit>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SpendLimitAudit> findSpendLimitAudits(SpendLimitAuditStore store, SpendLimitAuditQuery query) {
        return query.apply(store.list());
    }
}
