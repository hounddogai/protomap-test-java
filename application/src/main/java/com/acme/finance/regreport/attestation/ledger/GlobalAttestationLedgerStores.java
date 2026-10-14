package com.acme.finance.regreport.attestation.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalAttestationLedgerStores {
    private GlobalAttestationLedgerStores() {}

    public static GlobalAttestationLedgerStore newMemoryGlobalAttestationLedgerStore() {
        return new MemoryGlobalAttestationLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalAttestationLedgerStore newCachedGlobalAttestationLedgerStore(GlobalAttestationLedgerStore inner, int ttl, Clock clock) {
        return new CachedGlobalAttestationLedgerStore(
                inner,
                Caches.<GlobalAttestationLedger>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalAttestationLedger> findGlobalAttestationLedgers(GlobalAttestationLedgerStore store, GlobalAttestationLedgerQuery query) {
        return query.apply(store.list());
    }
}
