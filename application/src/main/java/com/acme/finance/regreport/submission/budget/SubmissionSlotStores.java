package com.acme.finance.regreport.submission.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionSlotStores {
    private SubmissionSlotStores() {}

    public static SubmissionSlotStore newMemorySubmissionSlotStore() {
        return new MemorySubmissionSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionSlotStore newCachedSubmissionSlotStore(SubmissionSlotStore inner, int ttl, Clock clock) {
        return new CachedSubmissionSlotStore(inner, Caches.<SubmissionSlot>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SubmissionSlot> findSubmissionSlots(SubmissionSlotStore store, SubmissionSlotQuery query) {
        return query.apply(store.list());
    }
}
