package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityPolicyRules {
    private LiquidityPolicyRules() {}

    public static LiquidityPolicyValidator defaultLiquidityPolicyValidator() {
        return new LiquidityPolicyValidator(
                new ArrayList<>(List.of(
                        new LiquidityPolicyCodeLengthRule(16),
                        new LiquidityPolicyRequiredPhoneRule("liquidity policy needs a value"),
                        new LiquidityPolicyLocaleLengthRule(86400))));
    }
}
