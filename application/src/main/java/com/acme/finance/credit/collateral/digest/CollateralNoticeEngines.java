package com.acme.finance.credit.collateral.digest;

import java.util.ArrayList;
import java.util.List;

public final class CollateralNoticeEngines {
    private CollateralNoticeEngines() {}

    public static CollateralNoticeEngine defaultCollateralNoticeEngine() {
        return new CollateralNoticeEngine(
                new ArrayList<>(List.of(
                        new RoundingCollateralNoticeAdjuster(0.05),
                        new CollateralNoticeAmountOffsetAdjuster(0.67),
                        new TieredCollateralNoticeAdjuster(
                                new ArrayList<>(List.of(5474.0, 7302.0)),
                                new ArrayList<>(List.of(1.18, 1.15))),
                        new PercentCollateralNoticeAdjuster(24.8),
                        new MinimumCollateralNoticeAdjuster(38.0))),
                new ArrayList<>(),
                1.2,
                49821.5);
    }
}
