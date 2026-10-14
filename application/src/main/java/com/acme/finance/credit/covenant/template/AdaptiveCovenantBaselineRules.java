package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveCovenantBaselineRules {
    private AdaptiveCovenantBaselineRules() {}

    public static AdaptiveCovenantBaselineValidator defaultAdaptiveCovenantBaselineValidator() {
        return new AdaptiveCovenantBaselineValidator(
                new ArrayList<>(List.of(
                        new AdaptiveCovenantBaselineCreatedAtRangeRule(16, 64),
                        new AdaptiveCovenantBaselineChannelLengthRule(120),
                        new AdaptiveCovenantBaselineRequiredLedgerCodeRule("adaptive covenant baseline needs this field"),
                        new AdaptiveCovenantBaselineLedgerCodeLengthRule(255),
                        new AdaptiveCovenantBaselineMinimumRangeRule(3.0, 636.6))));
    }
}
