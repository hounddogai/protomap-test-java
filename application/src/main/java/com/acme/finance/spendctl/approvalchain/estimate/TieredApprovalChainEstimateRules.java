package com.acme.finance.spendctl.approvalchain.estimate;

import java.util.ArrayList;
import java.util.List;

public final class TieredApprovalChainEstimateRules {
    private TieredApprovalChainEstimateRules() {}

    public static TieredApprovalChainEstimateValidator defaultTieredApprovalChainEstimateValidator() {
        return new TieredApprovalChainEstimateValidator(
                new ArrayList<>(List.of(
                        new TieredApprovalChainEstimateTitleLengthRule(3600),
                        new TieredApprovalChainEstimateAllowedPhoneRule(new ArrayList<>(List.of("strict"))),
                        new TieredApprovalChainEstimateRateRangeRule(5.0, 4255.8))));
    }
}
