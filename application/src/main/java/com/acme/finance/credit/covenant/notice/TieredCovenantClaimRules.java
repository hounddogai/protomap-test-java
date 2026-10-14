package com.acme.finance.credit.covenant.notice;

import java.util.ArrayList;
import java.util.List;

public final class TieredCovenantClaimRules {
    private TieredCovenantClaimRules() {}

    public static TieredCovenantClaimValidator defaultTieredCovenantClaimValidator() {
        return new TieredCovenantClaimValidator(
                new ArrayList<>(List.of(
                        new TieredCovenantClaimContactEmailLengthRule(16),
                        new TieredCovenantClaimAmountRangeRule(0.4, 246.6),
                        new TieredCovenantClaimRequiredCodeRule("tiered covenant claim needs this field"),
                        new TieredCovenantClaimLocaleLengthRule(1000))));
    }
}
