package com.acme.finance.spendctl.policybreach.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryPolicyBreachLedgerStores {
    private PrimaryPolicyBreachLedgerStores() {}

    public static PrimaryPolicyBreachLedgerStore newMemoryPrimaryPolicyBreachLedgerStore() {
        return new MemoryPrimaryPolicyBreachLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryPolicyBreachLedgerStore newCachedPrimaryPolicyBreachLedgerStore(PrimaryPolicyBreachLedgerStore inner, int ttl, Clock clock) {
        return new CachedPrimaryPolicyBreachLedgerStore(
                inner,
                Caches.<PrimaryPolicyBreachLedger>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryPolicyBreachLedger> findPrimaryPolicyBreachLedgers(PrimaryPolicyBreachLedgerStore store, PrimaryPolicyBreachLedgerQuery query) {
        return query.apply(store.list());
    }
}
