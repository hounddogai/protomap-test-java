package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleLedgerStores {
    private PaymentScheduleLedgerStores() {}

    public static PaymentScheduleLedgerStore newMemoryPaymentScheduleLedgerStore() {
        return new MemoryPaymentScheduleLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleLedgerStore newCachedPaymentScheduleLedgerStore(PaymentScheduleLedgerStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleLedgerStore(
                inner,
                Caches.<PaymentScheduleLedger>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleLedger> findPaymentScheduleLedgers(PaymentScheduleLedgerStore store, PaymentScheduleLedgerQuery query) {
        return query.apply(store.list());
    }
}
