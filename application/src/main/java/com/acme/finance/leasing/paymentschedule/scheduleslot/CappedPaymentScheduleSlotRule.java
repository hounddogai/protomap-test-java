package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.List;

/** A rule a capped payment schedule slot must pass. Check returns its problems, or none. */
public interface CappedPaymentScheduleSlotRule {
    List<String> check(CappedPaymentScheduleSlot item);
}
