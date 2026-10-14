package com.acme.finance.leasing.paymentschedule.scheduleitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleProposalStores {
    private PaymentScheduleProposalStores() {}

    public static PaymentScheduleProposalStore newMemoryPaymentScheduleProposalStore() {
        return new MemoryPaymentScheduleProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleProposalStore newCachedPaymentScheduleProposalStore(PaymentScheduleProposalStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleProposalStore(
                inner,
                Caches.<PaymentScheduleProposal>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleProposal> findPaymentScheduleProposals(PaymentScheduleProposalStore store, PaymentScheduleProposalQuery query) {
        return query.apply(store.list());
    }
}
