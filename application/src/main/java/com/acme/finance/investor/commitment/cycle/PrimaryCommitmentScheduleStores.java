package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryCommitmentScheduleStores {
    private PrimaryCommitmentScheduleStores() {}

    public static PrimaryCommitmentScheduleStore newMemoryPrimaryCommitmentScheduleStore() {
        return new MemoryPrimaryCommitmentScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryCommitmentScheduleStore newCachedPrimaryCommitmentScheduleStore(PrimaryCommitmentScheduleStore inner, int ttl, Clock clock) {
        return new CachedPrimaryCommitmentScheduleStore(
                inner,
                Caches.<PrimaryCommitmentSchedule>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryCommitmentSchedule> findPrimaryCommitmentSchedules(PrimaryCommitmentScheduleStore store, PrimaryCommitmentScheduleQuery query) {
        return query.apply(store.list());
    }
}
