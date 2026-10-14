package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentNoticeStores {
    private CommitmentNoticeStores() {}

    public static CommitmentNoticeStore newMemoryCommitmentNoticeStore() {
        return new MemoryCommitmentNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentNoticeStore newCachedCommitmentNoticeStore(CommitmentNoticeStore inner, int ttl, Clock clock) {
        return new CachedCommitmentNoticeStore(inner, Caches.<CommitmentNotice>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CommitmentNotice> findCommitmentNotices(CommitmentNoticeStore store, CommitmentNoticeQuery query) {
        return query.apply(store.list());
    }
}
