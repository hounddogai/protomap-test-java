package com.acme.finance.regreport.filing.baseline;

import java.util.ArrayList;
import java.util.List;

public final class LenientFilingGroupRules {
    private LenientFilingGroupRules() {}

    public static LenientFilingGroupValidator defaultLenientFilingGroupValidator() {
        return new LenientFilingGroupValidator(
                new ArrayList<>(List.of(
                        new LenientFilingGroupGraceDaysRangeRule(32, 120),
                        new LenientFilingGroupTitleLengthRule(1000),
                        new LenientFilingGroupAllowedTitleRule(new ArrayList<>(List.of("weighted", "batched", "regional"))),
                        new LenientFilingGroupCodePrefixRule("REF"),
                        new LenientFilingGroupChannelLengthRule(255),
                        new LenientFilingGroupCodeLengthRule(16))));
    }
}
