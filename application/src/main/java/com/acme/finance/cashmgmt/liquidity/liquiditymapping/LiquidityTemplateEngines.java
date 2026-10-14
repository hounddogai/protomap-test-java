package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityTemplateEngines {
    private LiquidityTemplateEngines() {}

    public static LiquidityTemplateEngine defaultLiquidityTemplateEngine() {
        return new LiquidityTemplateEngine(
                new ArrayList<>(List.of(
                        new MinimumLiquidityTemplateAdjuster(2.8),
                        new PercentLiquidityTemplateAdjuster(-8.2),
                        new LiquidityTemplateTenorDaysOffsetAdjuster(1.09),
                        new TieredLiquidityTemplateAdjuster(
                                new ArrayList<>(List.of(1213.0, 1823.0, 4750.0, 7081.0)),
                                new ArrayList<>(List.of(0.9, 0.98, 0.91, 0.89))),
                        new CapLiquidityTemplateAdjuster(18778.0),
                        new RoundingLiquidityTemplateAdjuster(1.0))),
                new ArrayList<>(),
                2.5,
                25008.6);
    }
}
