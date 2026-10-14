package com.acme.finance.credit.collateral.claim;

import java.util.ArrayList;
import java.util.List;

public final class CollateralClaimEngines {
    private CollateralClaimEngines() {}

    public static CollateralClaimEngine defaultCollateralClaimEngine() {
        return new CollateralClaimEngine(
                new ArrayList<>(List.of(
                        new CapCollateralClaimAdjuster(15426.0),
                        new CollateralClaimCeilingOffsetAdjuster(1.55),
                        new RoundingCollateralClaimAdjuster(0.5))),
                new ArrayList<>(),
                4.8,
                58496.6);
    }
}
