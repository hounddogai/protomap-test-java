package com.acme.finance.leasing.paymentschedule.draft;

import java.util.List;

/** A rule a payment schedule draft must pass. Check returns its problems, or none. */
public interface PaymentScheduleDraftRule {
    List<String> check(PaymentScheduleDraft item);
}
