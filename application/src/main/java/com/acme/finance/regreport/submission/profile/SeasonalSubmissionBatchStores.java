package com.acme.finance.regreport.submission.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalSubmissionBatchStores {
    private SeasonalSubmissionBatchStores() {}

    public static SeasonalSubmissionBatchStore newMemorySeasonalSubmissionBatchStore() {
        return new MemorySeasonalSubmissionBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalSubmissionBatchStore newCachedSeasonalSubmissionBatchStore(SeasonalSubmissionBatchStore inner, int ttl, Clock clock) {
        return new CachedSeasonalSubmissionBatchStore(
                inner,
                Caches.<SeasonalSubmissionBatch>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalSubmissionBatch> findSeasonalSubmissionBatches(SeasonalSubmissionBatchStore store, SeasonalSubmissionBatchQuery query) {
        return query.apply(store.list());
    }
}
