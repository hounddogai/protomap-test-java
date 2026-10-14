package com.acme.finance.spendctl.approvalchain.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainTierRules {
    private ApprovalChainTierRules() {}

    public static ApprovalChainTierValidator defaultApprovalChainTierValidator() {
        return new ApprovalChainTierValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainTierRequiredCodeRule("approval chain tier needs this field"),
                        new ApprovalChainTierRequiredUnitRule("approval chain tier needs an entry"),
                        new ApprovalChainTierAllowedInvoiceRefRule(new ArrayList<>(List.of("lenient", "global", "lenient"))),
                        new ApprovalChainTierInvoiceRefLengthRule(16))));
    }
}
