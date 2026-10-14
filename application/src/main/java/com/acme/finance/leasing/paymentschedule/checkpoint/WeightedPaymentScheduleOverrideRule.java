package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.List;

/** A rule a weighted payment schedule override must pass. Check returns its problems, or none. */
public interface WeightedPaymentScheduleOverrideRule {
    List<String> check(WeightedPaymentScheduleOverride item);
}
