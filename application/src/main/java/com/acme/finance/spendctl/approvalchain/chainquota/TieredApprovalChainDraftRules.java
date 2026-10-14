package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.List;

public final class TieredApprovalChainDraftRules {
    private TieredApprovalChainDraftRules() {}

    public static TieredApprovalChainDraftValidator defaultTieredApprovalChainDraftValidator() {
        return new TieredApprovalChainDraftValidator(
                new ArrayList<>(List.of(
                        new TieredApprovalChainDraftRequiredLabelRule("tiered approval chain draft needs a value"),
                        new TieredApprovalChainDraftLabelLengthRule(64),
                        new TieredApprovalChainDraftSegmentLengthRule(32),
                        new TieredApprovalChainDraftVisibleGuardRule(6.6),
                        new TieredApprovalChainDraftBudgetRangeRule(3.5, 2004.1),
                        new TieredApprovalChainDraftAllowedCodeRule(new ArrayList<>()))));
    }
}
