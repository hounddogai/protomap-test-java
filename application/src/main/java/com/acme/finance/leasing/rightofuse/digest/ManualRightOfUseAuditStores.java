package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualRightOfUseAuditStores {
    private ManualRightOfUseAuditStores() {}

    public static ManualRightOfUseAuditStore newMemoryManualRightOfUseAuditStore() {
        return new MemoryManualRightOfUseAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualRightOfUseAuditStore newCachedManualRightOfUseAuditStore(ManualRightOfUseAuditStore inner, int ttl, Clock clock) {
        return new CachedManualRightOfUseAuditStore(
                inner,
                Caches.<ManualRightOfUseAudit>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ManualRightOfUseAudit> findManualRightOfUseAudits(ManualRightOfUseAuditStore store, ManualRightOfUseAuditQuery query) {
        return query.apply(store.list());
    }
}
