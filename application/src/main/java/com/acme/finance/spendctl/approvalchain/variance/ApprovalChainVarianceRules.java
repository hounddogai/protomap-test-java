package com.acme.finance.spendctl.approvalchain.variance;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainVarianceRules {
    private ApprovalChainVarianceRules() {}

    public static ApprovalChainVarianceValidator defaultApprovalChainVarianceValidator() {
        return new ApprovalChainVarianceValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainVarianceAllowedNameRule(new ArrayList<>(List.of("adaptive"))),
                        new ApprovalChainVarianceExpiresAtRangeRule(80, 255),
                        new ApprovalChainVarianceRequiredLedgerCodeRule("approval chain variance needs an entry"),
                        new ApprovalChainVarianceInvoiceRefLengthRule(80),
                        new ApprovalChainVarianceFxRateRangeRule(3.8, 908.6),
                        new ApprovalChainVarianceCodeLengthRule(3600))));
    }
}
