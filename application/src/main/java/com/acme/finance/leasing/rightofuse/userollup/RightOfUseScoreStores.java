package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseScoreStores {
    private RightOfUseScoreStores() {}

    public static RightOfUseScoreStore newMemoryRightOfUseScoreStore() {
        return new MemoryRightOfUseScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseScoreStore newCachedRightOfUseScoreStore(RightOfUseScoreStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseScoreStore(inner, Caches.<RightOfUseScore>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RightOfUseScore> findRightOfUseScores(RightOfUseScoreStore store, RightOfUseScoreQuery query) {
        return query.apply(store.list());
    }
}
