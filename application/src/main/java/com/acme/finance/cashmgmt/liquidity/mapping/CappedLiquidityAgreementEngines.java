package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedLiquidityAgreementEngines {
    private CappedLiquidityAgreementEngines() {}

    public static CappedLiquidityAgreementEngine defaultCappedLiquidityAgreementEngine(Registry flags) {
        return new CappedLiquidityAgreementEngine(
                new ArrayList<>(List.of(
                        new PercentCappedLiquidityAgreementAdjuster(-2.8),
                        new TieredCappedLiquidityAgreementAdjuster(
                                new ArrayList<>(List.of(656.0, 6504.0)),
                                new ArrayList<>(List.of(1.07, 1.16))),
                        new FlaggedCappedLiquidityAgreementAdjuster(flags, "capped-liquidity-agreement-rolling", -3.3),
                        new CappedLiquidityAgreementMaximumOffsetAdjuster(0.29),
                        new MinimumCappedLiquidityAgreementAdjuster(20.6),
                        new NameCappedLiquidityAgreementAdjuster(new HashMap<>(Map.of("north", 1.36, "east", 1.18))))),
                new ArrayList<>(),
                1.8,
                68618.2);
    }
}
