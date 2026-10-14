package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnReservationRules {
    private StatutoryReturnReservationRules() {}

    public static StatutoryReturnReservationValidator defaultStatutoryReturnReservationValidator() {
        return new StatutoryReturnReservationValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnReservationRequiredNameRule("statutory return reservation needs a value"),
                        new StatutoryReturnReservationAllowedTitleRule(new ArrayList<>()),
                        new StatutoryReturnReservationNameLengthRule(64),
                        new StatutoryReturnReservationCodePrefixRule("Q"))));
    }
}
