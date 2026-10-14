package com.acme.finance.revrec.contract.assignment;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveContractReservationRules {
    private AdaptiveContractReservationRules() {}

    public static AdaptiveContractReservationValidator defaultAdaptiveContractReservationValidator() {
        return new AdaptiveContractReservationValidator(
                new ArrayList<>(List.of(
                        new AdaptiveContractReservationTenorDaysRangeRule(16, 1000),
                        new AdaptiveContractReservationRequiredCountryRule("adaptive contract reservation needs this field"),
                        new AdaptiveContractReservationRequiredLabelRule("adaptive contract reservation needs this field"),
                        new AdaptiveContractReservationRequiredCodeRule("adaptive contract reservation needs a value"))));
    }
}
