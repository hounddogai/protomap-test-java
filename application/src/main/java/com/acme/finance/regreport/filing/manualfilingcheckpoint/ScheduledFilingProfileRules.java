package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledFilingProfileRules {
    private ScheduledFilingProfileRules() {}

    public static ScheduledFilingProfileValidator defaultScheduledFilingProfileValidator() {
        return new ScheduledFilingProfileValidator(
                new ArrayList<>(List.of(
                        new ScheduledFilingProfileAllowedLocaleRule(new ArrayList<>(List.of("manual"))),
                        new ScheduledFilingProfileRequiredCodeRule("scheduled filing profile needs an entry"),
                        new ScheduledFilingProfileCodeLengthRule(120),
                        new ScheduledFilingProfileRequiredUnitRule("scheduled filing profile needs this field"),
                        new ScheduledFilingProfileCodePrefixRule("ACM"),
                        new ScheduledFilingProfileRequiredLabelRule("scheduled filing profile needs a value"))));
    }
}
