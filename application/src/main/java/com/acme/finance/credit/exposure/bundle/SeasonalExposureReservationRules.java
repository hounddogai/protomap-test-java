package com.acme.finance.credit.exposure.bundle;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalExposureReservationRules {
    private SeasonalExposureReservationRules() {}

    public static SeasonalExposureReservationValidator defaultSeasonalExposureReservationValidator() {
        return new SeasonalExposureReservationValidator(
                new ArrayList<>(List.of(
                        new SeasonalExposureReservationCodePrefixRule("REF"),
                        new SeasonalExposureReservationCodeLengthRule(32),
                        new SeasonalExposureReservationRequiredNotesRule("seasonal exposure reservation needs a value"),
                        new SeasonalExposureReservationCountryLengthRule(16),
                        new SeasonalExposureReservationTenorDaysRangeRule(1000, 3600))));
    }
}
