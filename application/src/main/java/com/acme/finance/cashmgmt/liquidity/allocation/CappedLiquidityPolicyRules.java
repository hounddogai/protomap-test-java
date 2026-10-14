package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.ArrayList;
import java.util.List;

public final class CappedLiquidityPolicyRules {
    private CappedLiquidityPolicyRules() {}

    public static CappedLiquidityPolicyValidator defaultCappedLiquidityPolicyValidator() {
        return new CappedLiquidityPolicyValidator(
                new ArrayList<>(List.of(
                        new CappedLiquidityPolicyRequiredLedgerCodeRule("capped liquidity policy needs an entry"),
                        new CappedLiquidityPolicyLabelLengthRule(32),
                        new CappedLiquidityPolicyRequiredCodeRule("capped liquidity policy needs a value"),
                        new CappedLiquidityPolicyAttemptsRangeRule(80, 120),
                        new CappedLiquidityPolicyLocaleLengthRule(3600))));
    }
}
