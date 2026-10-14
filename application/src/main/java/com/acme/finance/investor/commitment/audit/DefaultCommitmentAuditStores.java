package com.acme.finance.investor.commitment.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultCommitmentAuditStores {
    private DefaultCommitmentAuditStores() {}

    public static DefaultCommitmentAuditStore newMemoryDefaultCommitmentAuditStore() {
        return new MemoryDefaultCommitmentAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultCommitmentAuditStore newCachedDefaultCommitmentAuditStore(DefaultCommitmentAuditStore inner, int ttl, Clock clock) {
        return new CachedDefaultCommitmentAuditStore(
                inner,
                Caches.<DefaultCommitmentAudit>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DefaultCommitmentAudit> findDefaultCommitmentAudits(DefaultCommitmentAuditStore store, DefaultCommitmentAuditQuery query) {
        return query.apply(store.list());
    }
}
