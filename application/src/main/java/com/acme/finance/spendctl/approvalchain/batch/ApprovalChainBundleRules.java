package com.acme.finance.spendctl.approvalchain.batch;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainBundleRules {
    private ApprovalChainBundleRules() {}

    public static ApprovalChainBundleValidator defaultApprovalChainBundleValidator() {
        return new ApprovalChainBundleValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainBundleAllowedEntityCodeRule(new ArrayList<>(List.of("primary"))),
                        new ApprovalChainBundleRequiredInvoiceRefRule("approval chain bundle needs a value"),
                        new ApprovalChainBundleLabelLengthRule(120),
                        new ApprovalChainBundleCodeLengthRule(120),
                        new ApprovalChainBundleRequiredEntityCodeRule("approval chain bundle needs a value"))));
    }
}
