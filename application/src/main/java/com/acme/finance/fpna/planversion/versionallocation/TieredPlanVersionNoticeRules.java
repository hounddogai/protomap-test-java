package com.acme.finance.fpna.planversion.versionallocation;

import java.util.ArrayList;
import java.util.List;

public final class TieredPlanVersionNoticeRules {
    private TieredPlanVersionNoticeRules() {}

    public static TieredPlanVersionNoticeValidator defaultTieredPlanVersionNoticeValidator() {
        return new TieredPlanVersionNoticeValidator(
                new ArrayList<>(List.of(
                        new TieredPlanVersionNoticeRequiredChecksumRule("tiered plan version notice needs an entry"),
                        new TieredPlanVersionNoticeRequiredTitleRule("tiered plan version notice needs this field"),
                        new TieredPlanVersionNoticeAllowedSummaryRule(new ArrayList<>()),
                        new TieredPlanVersionNoticeApprovalLimitRangeRule(9.3, 2865.6),
                        new TieredPlanVersionNoticeExpiresAtRangeRule(255, 1000))));
    }
}
