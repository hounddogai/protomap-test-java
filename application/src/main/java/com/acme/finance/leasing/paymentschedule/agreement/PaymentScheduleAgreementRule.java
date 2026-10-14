package com.acme.finance.leasing.paymentschedule.agreement;

import java.util.List;

/** A rule a payment schedule agreement must pass. Check returns its problems, or none. */
public interface PaymentScheduleAgreementRule {
    List<String> check(PaymentScheduleAgreement item);
}
