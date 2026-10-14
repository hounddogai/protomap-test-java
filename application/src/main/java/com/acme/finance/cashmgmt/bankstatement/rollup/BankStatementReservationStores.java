package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementReservationStores {
    private BankStatementReservationStores() {}

    public static BankStatementReservationStore newMemoryBankStatementReservationStore() {
        return new MemoryBankStatementReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementReservationStore newCachedBankStatementReservationStore(BankStatementReservationStore inner, int ttl, Clock clock) {
        return new CachedBankStatementReservationStore(
                inner,
                Caches.<BankStatementReservation>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<BankStatementReservation> findBankStatementReservations(BankStatementReservationStore store, BankStatementReservationQuery query) {
        return query.apply(store.list());
    }
}
