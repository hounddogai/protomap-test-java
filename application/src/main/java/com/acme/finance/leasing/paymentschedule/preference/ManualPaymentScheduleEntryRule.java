package com.acme.finance.leasing.paymentschedule.preference;

import java.util.List;

/** A rule a manual payment schedule entry must pass. Check returns its problems, or none. */
public interface ManualPaymentScheduleEntryRule {
    List<String> check(ManualPaymentScheduleEntry item);
}
