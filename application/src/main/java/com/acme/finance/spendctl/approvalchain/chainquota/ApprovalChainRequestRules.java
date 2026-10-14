package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainRequestRules {
    private ApprovalChainRequestRules() {}

    public static ApprovalChainRequestValidator defaultApprovalChainRequestValidator() {
        return new ApprovalChainRequestValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainRequestMarginRangeRule(2.6, 3171.9),
                        new ApprovalChainRequestMaximumRangeRule(9.7, 1928.5),
                        new ApprovalChainRequestRequiredOwnerIdRule("approval chain request needs this field"),
                        new ApprovalChainRequestTitleLengthRule(1000))));
    }
}
