package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUsePolicyStores {
    private RightOfUsePolicyStores() {}

    public static RightOfUsePolicyStore newMemoryRightOfUsePolicyStore() {
        return new MemoryRightOfUsePolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUsePolicyStore newCachedRightOfUsePolicyStore(RightOfUsePolicyStore inner, int ttl, Clock clock) {
        return new CachedRightOfUsePolicyStore(inner, Caches.<RightOfUsePolicy>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RightOfUsePolicy> findRightOfUsePolicies(RightOfUsePolicyStore store, RightOfUsePolicyQuery query) {
        return query.apply(store.list());
    }
}
