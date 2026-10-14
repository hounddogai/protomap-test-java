package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnSegmentRules {
    private StatutoryReturnSegmentRules() {}

    public static StatutoryReturnSegmentValidator defaultStatutoryReturnSegmentValidator() {
        return new StatutoryReturnSegmentValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnSegmentUpdatedAtRangeRule(1000, 3600),
                        new StatutoryReturnSegmentCodeLengthRule(80),
                        new StatutoryReturnSegmentVersionRangeRule(32, 32),
                        new StatutoryReturnSegmentRequiredTitleRule("statutory return segment needs an entry"),
                        new StatutoryReturnSegmentCodePrefixRule("ACM"),
                        new StatutoryReturnSegmentTitleLengthRule(32))));
    }
}
