package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentAuditStores {
    private CommitmentAuditStores() {}

    public static CommitmentAuditStore newMemoryCommitmentAuditStore() {
        return new MemoryCommitmentAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentAuditStore newCachedCommitmentAuditStore(CommitmentAuditStore inner, int ttl, Clock clock) {
        return new CachedCommitmentAuditStore(inner, Caches.<CommitmentAudit>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CommitmentAudit> findCommitmentAudits(CommitmentAuditStore store, CommitmentAuditQuery query) {
        return query.apply(store.list());
    }
}
