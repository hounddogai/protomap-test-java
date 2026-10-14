package com.acme.finance.regreport.filing.summary;

import java.util.ArrayList;
import java.util.List;

public final class FilingReservationRules {
    private FilingReservationRules() {}

    public static FilingReservationValidator defaultFilingReservationValidator() {
        return new FilingReservationValidator(
                new ArrayList<>(List.of(
                        new FilingReservationTitleLengthRule(64),
                        new FilingReservationRequiredTitleRule("filing reservation needs an entry"),
                        new FilingReservationTenorDaysRangeRule(32, 255))));
    }
}
