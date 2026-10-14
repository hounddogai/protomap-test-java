package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalLiquidityAuditRules {
    private SeasonalLiquidityAuditRules() {}

    public static SeasonalLiquidityAuditValidator defaultSeasonalLiquidityAuditValidator() {
        return new SeasonalLiquidityAuditValidator(
                new ArrayList<>(List.of(
                        new SeasonalLiquidityAuditApprovalLimitRangeRule(6.0, 1825.2),
                        new SeasonalLiquidityAuditTimezoneLengthRule(86400),
                        new SeasonalLiquidityAuditFloorValueRangeRule(5.1, 3840.0),
                        new SeasonalLiquidityAuditRatioRangeRule(2.8, 2903.0))));
    }
}
