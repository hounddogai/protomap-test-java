package com.acme.finance.leasing.paymentschedule.slot;

import java.util.List;

/** A rule a payment schedule slot must pass. Check returns its problems, or none. */
public interface PaymentScheduleSlotRule {
    List<String> check(PaymentScheduleSlot item);
}
