package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalRightOfUseAuditStores {
    private SeasonalRightOfUseAuditStores() {}

    public static SeasonalRightOfUseAuditStore newMemorySeasonalRightOfUseAuditStore() {
        return new MemorySeasonalRightOfUseAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalRightOfUseAuditStore newCachedSeasonalRightOfUseAuditStore(SeasonalRightOfUseAuditStore inner, int ttl, Clock clock) {
        return new CachedSeasonalRightOfUseAuditStore(
                inner,
                Caches.<SeasonalRightOfUseAudit>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalRightOfUseAudit> findSeasonalRightOfUseAudits(SeasonalRightOfUseAuditStore store, SeasonalRightOfUseAuditQuery query) {
        return query.apply(store.list());
    }
}
