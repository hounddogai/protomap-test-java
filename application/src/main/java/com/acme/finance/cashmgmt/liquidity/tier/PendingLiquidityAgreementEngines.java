package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.ArrayList;
import java.util.List;

public final class PendingLiquidityAgreementEngines {
    private PendingLiquidityAgreementEngines() {}

    public static PendingLiquidityAgreementEngine defaultPendingLiquidityAgreementEngine() {
        return new PendingLiquidityAgreementEngine(
                new ArrayList<>(List.of(
                        new MinimumPendingLiquidityAgreementAdjuster(22.7),
                        new RoundingPendingLiquidityAgreementAdjuster(0.25),
                        new CapPendingLiquidityAgreementAdjuster(4283.0))),
                new ArrayList<>(),
                3.7,
                40219.3);
    }
}
