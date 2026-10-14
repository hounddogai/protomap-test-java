package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryTemplateScoreStores {
    private PrimaryTemplateScoreStores() {}

    public static PrimaryTemplateScoreStore newMemoryPrimaryTemplateScoreStore() {
        return new MemoryPrimaryTemplateScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryTemplateScoreStore newCachedPrimaryTemplateScoreStore(PrimaryTemplateScoreStore inner, int ttl, Clock clock) {
        return new CachedPrimaryTemplateScoreStore(
                inner,
                Caches.<PrimaryTemplateScore>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryTemplateScore> findPrimaryTemplateScores(PrimaryTemplateScoreStore store, PrimaryTemplateScoreQuery query) {
        return query.apply(store.list());
    }
}
