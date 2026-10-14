package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.ArrayList;
import java.util.List;

public final class PendingLiquidityAgreementRules {
    private PendingLiquidityAgreementRules() {}

    public static PendingLiquidityAgreementValidator defaultPendingLiquidityAgreementValidator() {
        return new PendingLiquidityAgreementValidator(
                new ArrayList<>(List.of(
                        new PendingLiquidityAgreementAllowedCodeRule(new ArrayList<>(List.of("fallback", "seasonal"))),
                        new PendingLiquidityAgreementRequiredTitleRule("pending liquidity agreement needs this field"),
                        new PendingLiquidityAgreementRequiredCodeRule("pending liquidity agreement needs this field"))));
    }
}
