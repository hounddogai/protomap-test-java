package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseBaselineRules {
    private RightOfUseBaselineRules() {}

    public static RightOfUseBaselineValidator defaultRightOfUseBaselineValidator() {
        return new RightOfUseBaselineValidator(
                new ArrayList<>(List.of(
                        new RightOfUseBaselineNameLengthRule(16),
                        new RightOfUseBaselineAttemptsRangeRule(16, 80),
                        new RightOfUseBaselineRequiredCodeRule("right of use baseline needs an entry"),
                        new RightOfUseBaselineReviewerLengthRule(86400),
                        new RightOfUseBaselineAllowedReviewerRule(new ArrayList<>(List.of("default", "rolling", "legacy"))),
                        new RightOfUseBaselineCodeLengthRule(32))));
    }
}
