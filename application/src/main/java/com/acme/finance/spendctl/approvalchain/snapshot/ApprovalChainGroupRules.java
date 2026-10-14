package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainGroupRules {
    private ApprovalChainGroupRules() {}

    public static ApprovalChainGroupValidator defaultApprovalChainGroupValidator() {
        return new ApprovalChainGroupValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainGroupRequiredCodeRule("approval chain group needs this field"),
                        new ApprovalChainGroupRequiredTitleRule("approval chain group needs a value"),
                        new ApprovalChainGroupCodeLengthRule(16),
                        new ApprovalChainGroupRequiredNotesRule("approval chain group needs this field"),
                        new ApprovalChainGroupNotesLengthRule(80))));
    }
}
