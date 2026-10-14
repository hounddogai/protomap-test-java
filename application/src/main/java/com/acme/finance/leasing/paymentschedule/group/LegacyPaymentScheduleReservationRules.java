package com.acme.finance.leasing.paymentschedule.group;

import java.util.ArrayList;
import java.util.List;

public final class LegacyPaymentScheduleReservationRules {
    private LegacyPaymentScheduleReservationRules() {}

    public static LegacyPaymentScheduleReservationValidator defaultLegacyPaymentScheduleReservationValidator() {
        return new LegacyPaymentScheduleReservationValidator(
                new ArrayList<>(List.of(
                        new LegacyPaymentScheduleReservationCodePrefixRule("X"),
                        new LegacyPaymentScheduleReservationAllowedCodeRule(
                                new ArrayList<>(List.of("weighted", "scheduled", "seasonal"))),
                        new LegacyPaymentScheduleReservationRequiredEntityCodeRule(
                                "legacy payment schedule reservation needs this field"),
                        new LegacyPaymentScheduleReservationRevisionRangeRule(64, 255),
                        new LegacyPaymentScheduleReservationTenorDaysRangeRule(16, 86400))));
    }
}
