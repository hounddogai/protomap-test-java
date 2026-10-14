package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnThresholdRules {
    private StatutoryReturnThresholdRules() {}

    public static StatutoryReturnThresholdValidator defaultStatutoryReturnThresholdValidator() {
        return new StatutoryReturnThresholdValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnThresholdGraceDaysRangeRule(32, 120),
                        new StatutoryReturnThresholdAllowedEntityCodeRule(new ArrayList<>()),
                        new StatutoryReturnThresholdRequiredCategoryRule("statutory return threshold needs this field"),
                        new StatutoryReturnThresholdCategoryLengthRule(32),
                        new StatutoryReturnThresholdEntityCodeLengthRule(3600))));
    }
}
