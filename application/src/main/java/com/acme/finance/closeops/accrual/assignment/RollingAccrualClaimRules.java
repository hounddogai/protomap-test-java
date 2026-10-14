package com.acme.finance.closeops.accrual.assignment;

import java.util.ArrayList;
import java.util.List;

public final class RollingAccrualClaimRules {
    private RollingAccrualClaimRules() {}

    public static RollingAccrualClaimValidator defaultRollingAccrualClaimValidator() {
        return new RollingAccrualClaimValidator(
                new ArrayList<>(List.of(
                        new RollingAccrualClaimCodeLengthRule(16),
                        new RollingAccrualClaimCodePrefixRule("ACM"),
                        new RollingAccrualClaimCreatedAtRangeRule(86400, 86400),
                        new RollingAccrualClaimSegmentLengthRule(255),
                        new RollingAccrualClaimAllowedCountryRule(new ArrayList<>(List.of("manual", "seasonal"))),
                        new RollingAccrualClaimRequiredNameRule("rolling accrual claim needs this field"))));
    }
}
