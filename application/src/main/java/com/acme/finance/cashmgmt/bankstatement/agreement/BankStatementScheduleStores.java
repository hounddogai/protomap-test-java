package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementScheduleStores {
    private BankStatementScheduleStores() {}

    public static BankStatementScheduleStore newMemoryBankStatementScheduleStore() {
        return new MemoryBankStatementScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementScheduleStore newCachedBankStatementScheduleStore(BankStatementScheduleStore inner, int ttl, Clock clock) {
        return new CachedBankStatementScheduleStore(
                inner,
                Caches.<BankStatementSchedule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<BankStatementSchedule> findBankStatementSchedules(BankStatementScheduleStore store, BankStatementScheduleQuery query) {
        return query.apply(store.list());
    }
}
