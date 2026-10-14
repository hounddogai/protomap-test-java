package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainNoticeRules {
    private ApprovalChainNoticeRules() {}

    public static ApprovalChainNoticeValidator defaultApprovalChainNoticeValidator() {
        return new ApprovalChainNoticeValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainNoticeRequiredNotesRule("approval chain notice needs this field"),
                        new ApprovalChainNoticeRequiredNameRule("approval chain notice needs a value"),
                        new ApprovalChainNoticeRequiredSegmentRule("approval chain notice needs a value"),
                        new ApprovalChainNoticeCodePrefixRule("Q"),
                        new ApprovalChainNoticeCodeLengthRule(64))));
    }
}
