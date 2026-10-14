package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalLiquidityRequestRules {
    private SeasonalLiquidityRequestRules() {}

    public static SeasonalLiquidityRequestValidator defaultSeasonalLiquidityRequestValidator() {
        return new SeasonalLiquidityRequestValidator(
                new ArrayList<>(List.of(
                        new SeasonalLiquidityRequestCodeLengthRule(3600),
                        new SeasonalLiquidityRequestRequiredCodeRule("seasonal liquidity request needs a value"),
                        new SeasonalLiquidityRequestDescriptionLengthRule(1000))));
    }
}
