package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachLedgerStores {
    private PolicyBreachLedgerStores() {}

    public static PolicyBreachLedgerStore newMemoryPolicyBreachLedgerStore() {
        return new MemoryPolicyBreachLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachLedgerStore newCachedPolicyBreachLedgerStore(PolicyBreachLedgerStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachLedgerStore(inner, Caches.<PolicyBreachLedger>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PolicyBreachLedger> findPolicyBreachLedgers(PolicyBreachLedgerStore store, PolicyBreachLedgerQuery query) {
        return query.apply(store.list());
    }
}
