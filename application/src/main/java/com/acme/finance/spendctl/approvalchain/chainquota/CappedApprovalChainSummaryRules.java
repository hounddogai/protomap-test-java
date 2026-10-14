package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.List;

public final class CappedApprovalChainSummaryRules {
    private CappedApprovalChainSummaryRules() {}

    public static CappedApprovalChainSummaryValidator defaultCappedApprovalChainSummaryValidator() {
        return new CappedApprovalChainSummaryValidator(
                new ArrayList<>(List.of(
                        new CappedApprovalChainSummaryArchivedGuardRule(32),
                        new CappedApprovalChainSummaryCodeLengthRule(255),
                        new CappedApprovalChainSummaryAllowedTitleRule(new ArrayList<>(List.of("primary", "tiered"))),
                        new CappedApprovalChainSummarySequenceRangeRule(120, 255),
                        new CappedApprovalChainSummaryRequiredTitleRule("capped approval chain summary needs this field"),
                        new CappedApprovalChainSummaryCodePrefixRule("REF"))));
    }
}
