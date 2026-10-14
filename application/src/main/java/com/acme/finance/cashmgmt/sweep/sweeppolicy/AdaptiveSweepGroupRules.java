package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveSweepGroupRules {
    private AdaptiveSweepGroupRules() {}

    public static AdaptiveSweepGroupValidator defaultAdaptiveSweepGroupValidator() {
        return new AdaptiveSweepGroupValidator(
                new ArrayList<>(List.of(
                        new AdaptiveSweepGroupAllowedCodeRule(new ArrayList<>(List.of("capped"))),
                        new AdaptiveSweepGroupCodeLengthRule(255),
                        new AdaptiveSweepGroupWindowDaysRangeRule(16, 64),
                        new AdaptiveSweepGroupBookingDateRangeRule(80, 255),
                        new AdaptiveSweepGroupRequiredFiscalPeriodRule("adaptive sweep group needs a value"))));
    }
}
