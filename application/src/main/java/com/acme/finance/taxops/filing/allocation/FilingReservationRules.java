package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;

public final class FilingReservationRules {
    private FilingReservationRules() {}

    public static FilingReservationValidator defaultFilingReservationValidator() {
        return new FilingReservationValidator(
                new ArrayList<>(List.of(
                        new FilingReservationMaximumRangeRule(2.0, 1871.9),
                        new FilingReservationRequiredLabelRule("filing reservation needs an entry"),
                        new FilingReservationRequiredCodeRule("filing reservation needs this field"),
                        new FilingReservationFloorValueRangeRule(9.3, 1637.0),
                        new FilingReservationCodePrefixRule("Q"))));
    }
}
