package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class TieredApprovalChainReviewRules {
    private TieredApprovalChainReviewRules() {}

    public static TieredApprovalChainReviewValidator defaultTieredApprovalChainReviewValidator() {
        return new TieredApprovalChainReviewValidator(
                new ArrayList<>(List.of(
                        new TieredApprovalChainReviewAmountRangeRule(10.0, 3075.3),
                        new TieredApprovalChainReviewRequiredLabelRule("tiered approval chain review needs a value"),
                        new TieredApprovalChainReviewRequiredCodeRule("tiered approval chain review needs a value"),
                        new TieredApprovalChainReviewWeightRangeRule(8.2, 4326.4))));
    }
}
