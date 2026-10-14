package com.acme.finance.regreport.attestation.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationLedgerStores {
    private AttestationLedgerStores() {}

    public static AttestationLedgerStore newMemoryAttestationLedgerStore() {
        return new MemoryAttestationLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationLedgerStore newCachedAttestationLedgerStore(AttestationLedgerStore inner, int ttl, Clock clock) {
        return new CachedAttestationLedgerStore(inner, Caches.<AttestationLedger>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AttestationLedger> findAttestationLedgers(AttestationLedgerStore store, AttestationLedgerQuery query) {
        return query.apply(store.list());
    }
}
