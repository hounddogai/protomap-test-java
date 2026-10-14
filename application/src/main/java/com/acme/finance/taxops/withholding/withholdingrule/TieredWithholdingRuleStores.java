package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredWithholdingRuleStores {
    private TieredWithholdingRuleStores() {}

    public static TieredWithholdingRuleStore newMemoryTieredWithholdingRuleStore() {
        return new MemoryTieredWithholdingRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredWithholdingRuleStore newCachedTieredWithholdingRuleStore(TieredWithholdingRuleStore inner, int ttl, Clock clock) {
        return new CachedTieredWithholdingRuleStore(
                inner,
                Caches.<TieredWithholdingRule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<TieredWithholdingRule> findTieredWithholdingRules(TieredWithholdingRuleStore store, TieredWithholdingRuleQuery query) {
        return query.apply(store.list());
    }
}
