package com.acme.finance.leasing.paymentschedule.group;

/** One step of the payment schedule ledger calculation. */
public interface PaymentScheduleLedgerAdjuster {
    String describe();

    double adjust(PaymentScheduleLedger item, double value);
}
