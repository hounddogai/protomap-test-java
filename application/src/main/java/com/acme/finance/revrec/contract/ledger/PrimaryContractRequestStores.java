package com.acme.finance.revrec.contract.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryContractRequestStores {
    private PrimaryContractRequestStores() {}

    public static PrimaryContractRequestStore newMemoryPrimaryContractRequestStore() {
        return new MemoryPrimaryContractRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryContractRequestStore newCachedPrimaryContractRequestStore(PrimaryContractRequestStore inner, int ttl, Clock clock) {
        return new CachedPrimaryContractRequestStore(
                inner,
                Caches.<PrimaryContractRequest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryContractRequest> findPrimaryContractRequests(PrimaryContractRequestStore store, PrimaryContractRequestQuery query) {
        return query.apply(store.list());
    }
}
