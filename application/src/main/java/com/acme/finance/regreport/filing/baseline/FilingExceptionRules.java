package com.acme.finance.regreport.filing.baseline;

import java.util.ArrayList;
import java.util.List;

public final class FilingExceptionRules {
    private FilingExceptionRules() {}

    public static FilingExceptionValidator defaultFilingExceptionValidator() {
        return new FilingExceptionValidator(
                new ArrayList<>(List.of(
                        new FilingExceptionAllowedLabelRule(new ArrayList<>(List.of("pending"))),
                        new FilingExceptionRequiredCodeRule("filing exception needs an entry"),
                        new FilingExceptionRequiredRegionRule("filing exception needs this field"),
                        new FilingExceptionWindowDaysRangeRule(32, 80),
                        new FilingExceptionCeilingRangeRule(3.4, 158.1))));
    }
}
