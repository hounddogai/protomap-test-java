package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualRightOfUseRollupStores {
    private ManualRightOfUseRollupStores() {}

    public static ManualRightOfUseRollupStore newMemoryManualRightOfUseRollupStore() {
        return new MemoryManualRightOfUseRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualRightOfUseRollupStore newCachedManualRightOfUseRollupStore(ManualRightOfUseRollupStore inner, int ttl, Clock clock) {
        return new CachedManualRightOfUseRollupStore(
                inner,
                Caches.<ManualRightOfUseRollup>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ManualRightOfUseRollup> findManualRightOfUseRollups(ManualRightOfUseRollupStore store, ManualRightOfUseRollupQuery query) {
        return query.apply(store.list());
    }
}
