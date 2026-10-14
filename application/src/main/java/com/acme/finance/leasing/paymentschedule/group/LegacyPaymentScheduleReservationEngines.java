package com.acme.finance.leasing.paymentschedule.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyPaymentScheduleReservationEngines {
    private LegacyPaymentScheduleReservationEngines() {}

    public static LegacyPaymentScheduleReservationEngine defaultLegacyPaymentScheduleReservationEngine() {
        return new LegacyPaymentScheduleReservationEngine(
                new ArrayList<>(List.of(
                        new RoundingLegacyPaymentScheduleReservationAdjuster(1.0),
                        new MinimumLegacyPaymentScheduleReservationAdjuster(11.6),
                        new PercentLegacyPaymentScheduleReservationAdjuster(12.0),
                        new CapLegacyPaymentScheduleReservationAdjuster(47559.0),
                        new LocaleLegacyPaymentScheduleReservationAdjuster(new HashMap<>(Map.of("central", 1.38))))),
                new ArrayList<>(),
                1.4,
                98147.7);
    }
}
