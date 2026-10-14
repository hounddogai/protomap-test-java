package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualCreditLineScoreStores {
    private ManualCreditLineScoreStores() {}

    public static ManualCreditLineScoreStore newMemoryManualCreditLineScoreStore() {
        return new MemoryManualCreditLineScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualCreditLineScoreStore newCachedManualCreditLineScoreStore(ManualCreditLineScoreStore inner, int ttl, Clock clock) {
        return new CachedManualCreditLineScoreStore(
                inner,
                Caches.<ManualCreditLineScore>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ManualCreditLineScore> findManualCreditLineScores(ManualCreditLineScoreStore store, ManualCreditLineScoreQuery query) {
        return query.apply(store.list());
    }
}
