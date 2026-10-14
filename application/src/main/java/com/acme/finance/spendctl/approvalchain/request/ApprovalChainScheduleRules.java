package com.acme.finance.spendctl.approvalchain.request;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainScheduleRules {
    private ApprovalChainScheduleRules() {}

    public static ApprovalChainScheduleValidator defaultApprovalChainScheduleValidator() {
        return new ApprovalChainScheduleValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainScheduleLedgerCodeLengthRule(1000),
                        new ApprovalChainScheduleRequiredEntityCodeRule("approval chain schedule needs a value"),
                        new ApprovalChainScheduleTitleLengthRule(120),
                        new ApprovalChainScheduleRequiredLedgerCodeRule("approval chain schedule needs this field"),
                        new ApprovalChainScheduleRequiredCodeRule("approval chain schedule needs a value"))));
    }
}
