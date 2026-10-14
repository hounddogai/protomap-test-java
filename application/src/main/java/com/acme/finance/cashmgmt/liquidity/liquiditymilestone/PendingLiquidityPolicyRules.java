package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.ArrayList;
import java.util.List;

public final class PendingLiquidityPolicyRules {
    private PendingLiquidityPolicyRules() {}

    public static PendingLiquidityPolicyValidator defaultPendingLiquidityPolicyValidator() {
        return new PendingLiquidityPolicyValidator(
                new ArrayList<>(List.of(
                        new PendingLiquidityPolicyChecksumLengthRule(3600),
                        new PendingLiquidityPolicyDiscountRangeRule(8.5, 4054.2),
                        new PendingLiquidityPolicyRequiredChecksumRule("pending liquidity policy needs this field"),
                        new PendingLiquidityPolicyNameLengthRule(32),
                        new PendingLiquidityPolicyRateRangeRule(6.4, 555.1))));
    }
}
