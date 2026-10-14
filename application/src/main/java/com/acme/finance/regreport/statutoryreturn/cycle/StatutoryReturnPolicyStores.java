package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnPolicyStores {
    private StatutoryReturnPolicyStores() {}

    public static StatutoryReturnPolicyStore newMemoryStatutoryReturnPolicyStore() {
        return new MemoryStatutoryReturnPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnPolicyStore newCachedStatutoryReturnPolicyStore(StatutoryReturnPolicyStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnPolicyStore(
                inner,
                Caches.<StatutoryReturnPolicy>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnPolicy> findStatutoryReturnPolicies(StatutoryReturnPolicyStore store, StatutoryReturnPolicyQuery query) {
        return query.apply(store.list());
    }
}
