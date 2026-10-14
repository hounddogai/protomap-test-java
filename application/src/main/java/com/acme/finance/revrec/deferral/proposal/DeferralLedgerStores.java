package com.acme.finance.revrec.deferral.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralLedgerStores {
    private DeferralLedgerStores() {}

    public static DeferralLedgerStore newMemoryDeferralLedgerStore() {
        return new MemoryDeferralLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralLedgerStore newCachedDeferralLedgerStore(DeferralLedgerStore inner, int ttl, Clock clock) {
        return new CachedDeferralLedgerStore(inner, Caches.<DeferralLedger>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<DeferralLedger> findDeferralLedgers(DeferralLedgerStore store, DeferralLedgerQuery query) {
        return query.apply(store.list());
    }
}
