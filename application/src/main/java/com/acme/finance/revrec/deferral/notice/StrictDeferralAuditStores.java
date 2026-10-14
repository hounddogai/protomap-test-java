package com.acme.finance.revrec.deferral.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictDeferralAuditStores {
    private StrictDeferralAuditStores() {}

    public static StrictDeferralAuditStore newMemoryStrictDeferralAuditStore() {
        return new MemoryStrictDeferralAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictDeferralAuditStore newCachedStrictDeferralAuditStore(StrictDeferralAuditStore inner, int ttl, Clock clock) {
        return new CachedStrictDeferralAuditStore(
                inner,
                Caches.<StrictDeferralAudit>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StrictDeferralAudit> findStrictDeferralAudits(StrictDeferralAuditStore store, StrictDeferralAuditQuery query) {
        return query.apply(store.list());
    }
}
