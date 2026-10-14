package com.acme.finance.taxops.nexus.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusScoreStores {
    private NexusScoreStores() {}

    public static NexusScoreStore newMemoryNexusScoreStore() {
        return new MemoryNexusScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusScoreStore newCachedNexusScoreStore(NexusScoreStore inner, int ttl, Clock clock) {
        return new CachedNexusScoreStore(inner, Caches.<NexusScore>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<NexusScore> findNexusScores(NexusScoreStore store, NexusScoreQuery query) {
        return query.apply(store.list());
    }
}
