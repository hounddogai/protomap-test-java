package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyPaymentScheduleReservationWorkflows {
    private LegacyPaymentScheduleReservationWorkflows() {}

    public static LegacyPaymentScheduleReservationDesk newLegacyPaymentScheduleReservationDesk(LegacyPaymentScheduleReservationStore store, Clock clock) {
        return new LegacyPaymentScheduleReservationDesk(
                store,
                LegacyPaymentScheduleReservationRules.defaultLegacyPaymentScheduleReservationValidator(),
                clock,
                new ArrayList<>(),
                LegacyPaymentScheduleReservationEngines.defaultLegacyPaymentScheduleReservationEngine());
    }
}
