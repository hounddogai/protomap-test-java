package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainMetricRules {
    private ApprovalChainMetricRules() {}

    public static ApprovalChainMetricValidator defaultApprovalChainMetricValidator() {
        return new ApprovalChainMetricValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainMetricRequiredCodeRule("approval chain metric needs a value"),
                        new ApprovalChainMetricRequiredPhoneRule("approval chain metric needs a value"),
                        new ApprovalChainMetricCodePrefixRule("REF"),
                        new ApprovalChainMetricSummaryLengthRule(86400),
                        new ApprovalChainMetricWeightRangeRule(6.3, 2189.7),
                        new ApprovalChainMetricCodeLengthRule(16))));
    }
}
