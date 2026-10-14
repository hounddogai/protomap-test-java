package com.acme.finance.regreport.submission.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultSubmissionRollupStores {
    private DefaultSubmissionRollupStores() {}

    public static DefaultSubmissionRollupStore newMemoryDefaultSubmissionRollupStore() {
        return new MemoryDefaultSubmissionRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultSubmissionRollupStore newCachedDefaultSubmissionRollupStore(DefaultSubmissionRollupStore inner, int ttl, Clock clock) {
        return new CachedDefaultSubmissionRollupStore(
                inner,
                Caches.<DefaultSubmissionRollup>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DefaultSubmissionRollup> findDefaultSubmissionRollups(DefaultSubmissionRollupStore store, DefaultSubmissionRollupQuery query) {
        return query.apply(store.list());
    }
}
