package com.acme.finance.spendctl.approvalchain.forecast;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainForecastRules {
    private ApprovalChainForecastRules() {}

    public static ApprovalChainForecastValidator defaultApprovalChainForecastValidator() {
        return new ApprovalChainForecastValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainForecastMaximumRangeRule(7.5, 2524.1),
                        new ApprovalChainForecastAllowedCodeRule(new ArrayList<>(List.of("legacy", "tiered"))),
                        new ApprovalChainForecastRequiredCodeRule("approval chain forecast needs an entry"),
                        new ApprovalChainForecastCodePrefixRule("ACM"),
                        new ApprovalChainForecastCodeLengthRule(86400))));
    }
}
