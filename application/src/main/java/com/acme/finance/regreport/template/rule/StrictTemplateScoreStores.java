package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictTemplateScoreStores {
    private StrictTemplateScoreStores() {}

    public static StrictTemplateScoreStore newMemoryStrictTemplateScoreStore() {
        return new MemoryStrictTemplateScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictTemplateScoreStore newCachedStrictTemplateScoreStore(StrictTemplateScoreStore inner, int ttl, Clock clock) {
        return new CachedStrictTemplateScoreStore(
                inner,
                Caches.<StrictTemplateScore>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StrictTemplateScore> findStrictTemplateScores(StrictTemplateScoreStore store, StrictTemplateScoreQuery query) {
        return query.apply(store.list());
    }
}
