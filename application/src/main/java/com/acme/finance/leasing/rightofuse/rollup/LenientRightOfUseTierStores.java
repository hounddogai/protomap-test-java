package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientRightOfUseTierStores {
    private LenientRightOfUseTierStores() {}

    public static LenientRightOfUseTierStore newMemoryLenientRightOfUseTierStore() {
        return new MemoryLenientRightOfUseTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientRightOfUseTierStore newCachedLenientRightOfUseTierStore(LenientRightOfUseTierStore inner, int ttl, Clock clock) {
        return new CachedLenientRightOfUseTierStore(
                inner,
                Caches.<LenientRightOfUseTier>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LenientRightOfUseTier> findLenientRightOfUseTiers(LenientRightOfUseTierStore store, LenientRightOfUseTierQuery query) {
        return query.apply(store.list());
    }
}
