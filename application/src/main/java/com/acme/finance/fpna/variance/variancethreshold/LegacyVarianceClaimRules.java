package com.acme.finance.fpna.variance.variancethreshold;

import java.util.ArrayList;
import java.util.List;

public final class LegacyVarianceClaimRules {
    private LegacyVarianceClaimRules() {}

    public static LegacyVarianceClaimValidator defaultLegacyVarianceClaimValidator() {
        return new LegacyVarianceClaimValidator(
                new ArrayList<>(List.of(
                        new LegacyVarianceClaimRequiredCodeRule("legacy variance claim needs this field"),
                        new LegacyVarianceClaimRequiredLabelRule("legacy variance claim needs an entry"),
                        new LegacyVarianceClaimApprovalLimitRangeRule(1.7, 1790.2),
                        new LegacyVarianceClaimInterestRateRangeRule(7.3, 3154.0),
                        new LegacyVarianceClaimSegmentLengthRule(16),
                        new LegacyVarianceClaimPinnedGuardRule(86400))));
    }
}
