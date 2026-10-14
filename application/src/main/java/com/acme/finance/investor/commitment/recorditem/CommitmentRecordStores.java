package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentRecordStores {
    private CommitmentRecordStores() {}

    public static CommitmentRecordStore newMemoryCommitmentRecordStore() {
        return new MemoryCommitmentRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentRecordStore newCachedCommitmentRecordStore(CommitmentRecordStore inner, int ttl, Clock clock) {
        return new CachedCommitmentRecordStore(inner, Caches.<CommitmentRecord>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CommitmentRecord> findCommitmentRecords(CommitmentRecordStore store, CommitmentRecordQuery query) {
        return query.apply(store.list());
    }
}
