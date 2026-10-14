package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainOverrideRules {
    private ApprovalChainOverrideRules() {}

    public static ApprovalChainOverrideValidator defaultApprovalChainOverrideValidator() {
        return new ApprovalChainOverrideValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainOverrideNameLengthRule(86400),
                        new ApprovalChainOverrideVersionRangeRule(120, 3600),
                        new ApprovalChainOverrideCodeLengthRule(80),
                        new ApprovalChainOverrideRevisionRangeRule(255, 86400))));
    }
}
