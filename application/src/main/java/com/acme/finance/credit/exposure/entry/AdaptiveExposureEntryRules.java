package com.acme.finance.credit.exposure.entry;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveExposureEntryRules {
    private AdaptiveExposureEntryRules() {}

    public static AdaptiveExposureEntryValidator defaultAdaptiveExposureEntryValidator() {
        return new AdaptiveExposureEntryValidator(
                new ArrayList<>(List.of(
                        new AdaptiveExposureEntryCreatedAtRangeRule(3600, 86400),
                        new AdaptiveExposureEntryRequiredTitleRule("adaptive exposure entry needs a value"),
                        new AdaptiveExposureEntrySequenceRangeRule(80, 3600),
                        new AdaptiveExposureEntryRequiredTimezoneRule("adaptive exposure entry needs this field"),
                        new AdaptiveExposureEntryRequiredUnitRule("adaptive exposure entry needs this field"))));
    }
}
