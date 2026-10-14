package com.acme.finance.cashmgmt.bankstatement.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingBankStatementReservationStores {
    private RollingBankStatementReservationStores() {}

    public static RollingBankStatementReservationStore newMemoryRollingBankStatementReservationStore() {
        return new MemoryRollingBankStatementReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingBankStatementReservationStore newCachedRollingBankStatementReservationStore(RollingBankStatementReservationStore inner, int ttl, Clock clock) {
        return new CachedRollingBankStatementReservationStore(
                inner,
                Caches.<RollingBankStatementReservation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RollingBankStatementReservation> findRollingBankStatementReservations(RollingBankStatementReservationStore store, RollingBankStatementReservationQuery query) {
        return query.apply(store.list());
    }
}
