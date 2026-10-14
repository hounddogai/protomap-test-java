package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.ArrayList;
import java.util.List;

public final class CappedLiquidityAgreementRules {
    private CappedLiquidityAgreementRules() {}

    public static CappedLiquidityAgreementValidator defaultCappedLiquidityAgreementValidator() {
        return new CappedLiquidityAgreementValidator(
                new ArrayList<>(List.of(
                        new CappedLiquidityAgreementRequiredNameRule("capped liquidity agreement needs a value"),
                        new CappedLiquidityAgreementBudgetRangeRule(2.5, 4022.6),
                        new CappedLiquidityAgreementCodePrefixRule("X"),
                        new CappedLiquidityAgreementReviewerLengthRule(32),
                        new CappedLiquidityAgreementNameLengthRule(64),
                        new CappedLiquidityAgreementCodeLengthRule(255))));
    }
}
