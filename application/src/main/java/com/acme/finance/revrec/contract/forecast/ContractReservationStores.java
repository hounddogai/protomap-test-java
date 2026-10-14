package com.acme.finance.revrec.contract.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractReservationStores {
    private ContractReservationStores() {}

    public static ContractReservationStore newMemoryContractReservationStore() {
        return new MemoryContractReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractReservationStore newCachedContractReservationStore(ContractReservationStore inner, int ttl, Clock clock) {
        return new CachedContractReservationStore(
                inner,
                Caches.<ContractReservation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ContractReservation> findContractReservations(ContractReservationStore store, ContractReservationQuery query) {
        return query.apply(store.list());
    }
}
