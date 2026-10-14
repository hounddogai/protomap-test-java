package com.acme.finance.investor.fund.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class LegacyFundTargetRules {
    private LegacyFundTargetRules() {}

    public static LegacyFundTargetValidator defaultLegacyFundTargetValidator() {
        return new LegacyFundTargetValidator(
                new ArrayList<>(List.of(
                        new LegacyFundTargetLabelLengthRule(16),
                        new LegacyFundTargetCodeLengthRule(86400),
                        new LegacyFundTargetCodePrefixRule("ACM"),
                        new LegacyFundTargetRequiredLabelRule("legacy fund target needs this field"),
                        new LegacyFundTargetAllowedCodeRule(new ArrayList<>(List.of("legacy", "manual"))),
                        new LegacyFundTargetMaximumRangeRule(8.9, 4320.6))));
    }
}
