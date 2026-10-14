package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledPaymentScheduleProposalStores {
    private ScheduledPaymentScheduleProposalStores() {}

    public static ScheduledPaymentScheduleProposalStore newMemoryScheduledPaymentScheduleProposalStore() {
        return new MemoryScheduledPaymentScheduleProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledPaymentScheduleProposalStore newCachedScheduledPaymentScheduleProposalStore(ScheduledPaymentScheduleProposalStore inner, int ttl, Clock clock) {
        return new CachedScheduledPaymentScheduleProposalStore(
                inner,
                Caches.<ScheduledPaymentScheduleProposal>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledPaymentScheduleProposal> findScheduledPaymentScheduleProposals(ScheduledPaymentScheduleProposalStore store, ScheduledPaymentScheduleProposalQuery query) {
        return query.apply(store.list());
    }
}
