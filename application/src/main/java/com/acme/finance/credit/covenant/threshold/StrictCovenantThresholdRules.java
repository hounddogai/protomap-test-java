package com.acme.finance.credit.covenant.threshold;

import java.util.ArrayList;
import java.util.List;

public final class StrictCovenantThresholdRules {
    private StrictCovenantThresholdRules() {}

    public static StrictCovenantThresholdValidator defaultStrictCovenantThresholdValidator() {
        return new StrictCovenantThresholdValidator(
                new ArrayList<>(List.of(
                        new StrictCovenantThresholdEndsAtRangeRule(16, 255),
                        new StrictCovenantThresholdRequiredChannelRule("strict covenant threshold needs this field"),
                        new StrictCovenantThresholdNameLengthRule(80),
                        new StrictCovenantThresholdChannelLengthRule(16),
                        new StrictCovenantThresholdRequiredCodeRule("strict covenant threshold needs an entry"),
                        new StrictCovenantThresholdRequiredSourceRule("strict covenant threshold needs an entry"))));
    }
}
