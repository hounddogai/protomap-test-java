package com.acme.finance.leasing.paymentschedule.group;

public final class PaymentScheduleLedgers {
    private PaymentScheduleLedgers() {}

    /** Starts a payment schedule ledger in status created. */
    public static PaymentScheduleLedger newPaymentScheduleLedger(String code, String name) {
        return new PaymentScheduleLedger(
                code,
                name,
                "",
                0,
                0,
                "",
                "",
                0,
                0,
                "",
                "",
                PaymentScheduleLedgerStatus.CREATED);
    }
}
