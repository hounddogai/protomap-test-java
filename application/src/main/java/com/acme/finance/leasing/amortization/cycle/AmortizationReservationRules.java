package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationReservationRules {
    private AmortizationReservationRules() {}

    public static AmortizationReservationValidator defaultAmortizationReservationValidator() {
        return new AmortizationReservationValidator(
                new ArrayList<>(List.of(
                        new AmortizationReservationAllowedNameRule(new ArrayList<>()),
                        new AmortizationReservationBudgetRangeRule(5.8, 1144.1),
                        new AmortizationReservationVisibleGuardRule(4.5),
                        new AmortizationReservationCodePrefixRule("X"),
                        new AmortizationReservationRequiredNameRule("amortization reservation needs an entry"))));
    }
}
