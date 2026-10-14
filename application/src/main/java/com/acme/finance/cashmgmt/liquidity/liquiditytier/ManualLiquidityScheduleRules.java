package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import java.util.ArrayList;
import java.util.List;

public final class ManualLiquidityScheduleRules {
    private ManualLiquidityScheduleRules() {}

    public static ManualLiquidityScheduleValidator defaultManualLiquidityScheduleValidator() {
        return new ManualLiquidityScheduleValidator(
                new ArrayList<>(List.of(
                        new ManualLiquidityScheduleAllowedCodeRule(new ArrayList<>(List.of("tiered"))),
                        new ManualLiquidityScheduleRequiredTimezoneRule("manual liquidity schedule needs an entry"),
                        new ManualLiquidityScheduleCodeLengthRule(16))));
    }
}
