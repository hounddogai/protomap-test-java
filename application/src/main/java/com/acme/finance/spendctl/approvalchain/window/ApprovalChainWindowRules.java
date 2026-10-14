package com.acme.finance.spendctl.approvalchain.window;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainWindowRules {
    private ApprovalChainWindowRules() {}

    public static ApprovalChainWindowValidator defaultApprovalChainWindowValidator() {
        return new ApprovalChainWindowValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainWindowStartsAtRangeRule(120, 255),
                        new ApprovalChainWindowExternalRefLengthRule(80),
                        new ApprovalChainWindowPhoneLengthRule(3600))));
    }
}
