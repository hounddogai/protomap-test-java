package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityAgreementRules {
    private LiquidityAgreementRules() {}

    public static LiquidityAgreementValidator defaultLiquidityAgreementValidator() {
        return new LiquidityAgreementValidator(
                new ArrayList<>(List.of(
                        new LiquidityAgreementDiscountRangeRule(0.5, 563.7),
                        new LiquidityAgreementCodePrefixRule("X"),
                        new LiquidityAgreementCounterpartyLengthRule(16),
                        new LiquidityAgreementLabelLengthRule(64))));
    }
}
