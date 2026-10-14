package com.acme.finance.leasing.paymentschedule.group;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule ledgers by code. */
public interface PaymentScheduleLedgerStore {
    Optional<PaymentScheduleLedger> find(String code);

    void save(PaymentScheduleLedger item);

    boolean remove(String code);

    List<PaymentScheduleLedger> list();
}
