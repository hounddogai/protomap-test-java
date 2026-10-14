package com.acme.finance.leasing.paymentschedule.group;

import java.util.List;

/** A rule a legacy payment schedule reservation must pass. Check returns its problems, or none. */
public interface LegacyPaymentScheduleReservationRule {
    List<String> check(LegacyPaymentScheduleReservation item);
}
