package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualCommitmentRecordStores {
    private ManualCommitmentRecordStores() {}

    public static ManualCommitmentRecordStore newMemoryManualCommitmentRecordStore() {
        return new MemoryManualCommitmentRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualCommitmentRecordStore newCachedManualCommitmentRecordStore(ManualCommitmentRecordStore inner, int ttl, Clock clock) {
        return new CachedManualCommitmentRecordStore(
                inner,
                Caches.<ManualCommitmentRecord>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ManualCommitmentRecord> findManualCommitmentRecords(ManualCommitmentRecordStore store, ManualCommitmentRecordQuery query) {
        return query.apply(store.list());
    }
}
