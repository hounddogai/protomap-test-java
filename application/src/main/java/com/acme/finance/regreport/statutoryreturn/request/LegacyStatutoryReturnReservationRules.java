package com.acme.finance.regreport.statutoryreturn.request;

import java.util.ArrayList;
import java.util.List;

public final class LegacyStatutoryReturnReservationRules {
    private LegacyStatutoryReturnReservationRules() {}

    public static LegacyStatutoryReturnReservationValidator defaultLegacyStatutoryReturnReservationValidator() {
        return new LegacyStatutoryReturnReservationValidator(
                new ArrayList<>(List.of(
                        new LegacyStatutoryReturnReservationCodeLengthRule(80),
                        new LegacyStatutoryReturnReservationBudgetRangeRule(8.0, 3806.2),
                        new LegacyStatutoryReturnReservationRequiredNameRule(
                                "legacy statutory return reservation needs an entry"),
                        new LegacyStatutoryReturnReservationRequiredCodeRule(
                                "legacy statutory return reservation needs this field"),
                        new LegacyStatutoryReturnReservationNameLengthRule(16),
                        new LegacyStatutoryReturnReservationTagsLimitRule(
                                255,
                                new ArrayList<>(List.of("scheduled", "strict", "manual"))))));
    }
}
