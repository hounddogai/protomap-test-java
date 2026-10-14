package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseRuleStores {
    private RightOfUseRuleStores() {}

    public static RightOfUseRuleStore newMemoryRightOfUseRuleStore() {
        return new MemoryRightOfUseRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseRuleStore newCachedRightOfUseRuleStore(RightOfUseRuleStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseRuleStore(inner, Caches.<RightOfUseRule>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RightOfUseRule> findRightOfUseRules(RightOfUseRuleStore store, RightOfUseRuleQuery query) {
        return query.apply(store.list());
    }
}
