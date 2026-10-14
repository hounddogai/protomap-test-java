package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainDraftRules {
    private ApprovalChainDraftRules() {}

    public static ApprovalChainDraftValidator defaultApprovalChainDraftValidator() {
        return new ApprovalChainDraftValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainDraftCodePrefixRule("X"),
                        new ApprovalChainDraftRequiredTitleRule("approval chain draft needs a value"),
                        new ApprovalChainDraftTitleLengthRule(3600),
                        new ApprovalChainDraftRequiredContactEmailRule("approval chain draft needs an entry"),
                        new ApprovalChainDraftCodeLengthRule(16))));
    }
}
