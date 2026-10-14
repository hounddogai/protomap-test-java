package com.acme.finance.spendctl.approvalchain.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainTemplateRules {
    private ApprovalChainTemplateRules() {}

    public static ApprovalChainTemplateValidator defaultApprovalChainTemplateValidator() {
        return new ApprovalChainTemplateValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainTemplateRatioRangeRule(7.0, 3259.5),
                        new ApprovalChainTemplateNameLengthRule(120),
                        new ApprovalChainTemplateRequiredSummaryRule("approval chain template needs this field"))));
    }
}
