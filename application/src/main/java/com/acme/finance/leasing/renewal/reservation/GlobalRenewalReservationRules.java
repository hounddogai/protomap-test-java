package com.acme.finance.leasing.renewal.reservation;

import java.util.ArrayList;
import java.util.List;

public final class GlobalRenewalReservationRules {
    private GlobalRenewalReservationRules() {}

    public static GlobalRenewalReservationValidator defaultGlobalRenewalReservationValidator() {
        return new GlobalRenewalReservationValidator(
                new ArrayList<>(List.of(
                        new GlobalRenewalReservationPinnedGuardRule(9.3),
                        new GlobalRenewalReservationRateRangeRule(7.7, 1373.5),
                        new GlobalRenewalReservationCodePrefixRule("OPS"),
                        new GlobalRenewalReservationRequiredCodeRule("global renewal reservation needs a value"),
                        new GlobalRenewalReservationLabelLengthRule(64))));
    }
}
