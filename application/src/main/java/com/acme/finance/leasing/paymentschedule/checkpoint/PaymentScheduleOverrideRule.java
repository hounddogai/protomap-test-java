package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.List;

/** A rule a payment schedule override must pass. Check returns its problems, or none. */
public interface PaymentScheduleOverrideRule {
    List<String> check(PaymentScheduleOverride item);
}
