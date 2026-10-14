package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import java.util.ArrayList;
import java.util.List;

public final class LenientLiquidityScheduleRules {
    private LenientLiquidityScheduleRules() {}

    public static LenientLiquidityScheduleValidator defaultLenientLiquidityScheduleValidator() {
        return new LenientLiquidityScheduleValidator(
                new ArrayList<>(List.of(
                        new LenientLiquidityScheduleValueDateRangeRule(120, 255),
                        new LenientLiquidityScheduleRequiredDescriptionRule("lenient liquidity schedule needs an entry"),
                        new LenientLiquidityScheduleAllowedCodeRule(new ArrayList<>()),
                        new LenientLiquidityScheduleMarginRangeRule(2.0, 2429.8),
                        new LenientLiquidityScheduleApprovalLimitRangeRule(6.9, 1750.4),
                        new LenientLiquidityScheduleCodeLengthRule(16))));
    }
}
