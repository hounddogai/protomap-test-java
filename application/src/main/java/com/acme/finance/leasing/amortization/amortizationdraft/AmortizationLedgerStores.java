package com.acme.finance.leasing.amortization.amortizationdraft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationLedgerStores {
    private AmortizationLedgerStores() {}

    public static AmortizationLedgerStore newMemoryAmortizationLedgerStore() {
        return new MemoryAmortizationLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationLedgerStore newCachedAmortizationLedgerStore(AmortizationLedgerStore inner, int ttl, Clock clock) {
        return new CachedAmortizationLedgerStore(inner, Caches.<AmortizationLedger>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<AmortizationLedger> findAmortizationLedgers(AmortizationLedgerStore store, AmortizationLedgerQuery query) {
        return query.apply(store.list());
    }
}
