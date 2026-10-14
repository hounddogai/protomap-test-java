package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachDraftStores {
    private PolicyBreachDraftStores() {}

    public static PolicyBreachDraftStore newMemoryPolicyBreachDraftStore() {
        return new MemoryPolicyBreachDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachDraftStore newCachedPolicyBreachDraftStore(PolicyBreachDraftStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachDraftStore(inner, Caches.<PolicyBreachDraft>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PolicyBreachDraft> findPolicyBreachDrafts(PolicyBreachDraftStore store, PolicyBreachDraftQuery query) {
        return query.apply(store.list());
    }
}
