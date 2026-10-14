package com.acme.finance.taxops.withholding.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingScheduleStores {
    private WithholdingScheduleStores() {}

    public static WithholdingScheduleStore newMemoryWithholdingScheduleStore() {
        return new MemoryWithholdingScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingScheduleStore newCachedWithholdingScheduleStore(WithholdingScheduleStore inner, int ttl, Clock clock) {
        return new CachedWithholdingScheduleStore(
                inner,
                Caches.<WithholdingSchedule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WithholdingSchedule> findWithholdingSchedules(WithholdingScheduleStore store, WithholdingScheduleQuery query) {
        return query.apply(store.list());
    }
}
