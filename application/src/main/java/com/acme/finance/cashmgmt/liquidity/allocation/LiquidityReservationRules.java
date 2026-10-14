package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityReservationRules {
    private LiquidityReservationRules() {}

    public static LiquidityReservationValidator defaultLiquidityReservationValidator() {
        return new LiquidityReservationValidator(
                new ArrayList<>(List.of(
                        new LiquidityReservationRequiredTitleRule("liquidity reservation needs this field"),
                        new LiquidityReservationTitleLengthRule(16),
                        new LiquidityReservationCodePrefixRule("ACM"))));
    }
}
