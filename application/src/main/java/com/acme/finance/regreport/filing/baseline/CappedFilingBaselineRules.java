package com.acme.finance.regreport.filing.baseline;

import java.util.ArrayList;
import java.util.List;

public final class CappedFilingBaselineRules {
    private CappedFilingBaselineRules() {}

    public static CappedFilingBaselineValidator defaultCappedFilingBaselineValidator() {
        return new CappedFilingBaselineValidator(
                new ArrayList<>(List.of(
                        new CappedFilingBaselineLimitRangeRule(32, 255),
                        new CappedFilingBaselineRequiredGlAccountRule("capped filing baseline needs this field"),
                        new CappedFilingBaselineNameLengthRule(86400),
                        new CappedFilingBaselineAllowedCodeRule(new ArrayList<>(List.of("weighted", "pending", "batched"))),
                        new CappedFilingBaselineCodeLengthRule(3600))));
    }
}
