package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.ArrayList;
import java.util.List;

public final class GlobalApprovalChainProfileRules {
    private GlobalApprovalChainProfileRules() {}

    public static GlobalApprovalChainProfileValidator defaultGlobalApprovalChainProfileValidator() {
        return new GlobalApprovalChainProfileValidator(
                new ArrayList<>(List.of(
                        new GlobalApprovalChainProfileCodePrefixRule("X"),
                        new GlobalApprovalChainProfileSequenceRangeRule(64, 64),
                        new GlobalApprovalChainProfileAllowedTitleRule(new ArrayList<>(List.of("batched", "strict"))),
                        new GlobalApprovalChainProfileCodeLengthRule(32),
                        new GlobalApprovalChainProfileMinimumRangeRule(4.1, 4350.2),
                        new GlobalApprovalChainProfileTaxRateRangeRule(2.5, 1986.4))));
    }
}
