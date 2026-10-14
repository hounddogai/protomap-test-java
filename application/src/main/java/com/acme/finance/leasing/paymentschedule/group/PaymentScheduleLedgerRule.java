package com.acme.finance.leasing.paymentschedule.group;

import java.util.List;

/** A rule a payment schedule ledger must pass. Check returns its problems, or none. */
public interface PaymentScheduleLedgerRule {
    List<String> check(PaymentScheduleLedger item);
}
