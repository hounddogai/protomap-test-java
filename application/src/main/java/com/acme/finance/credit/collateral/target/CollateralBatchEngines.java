package com.acme.finance.credit.collateral.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CollateralBatchEngines {
    private CollateralBatchEngines() {}

    public static CollateralBatchEngine defaultCollateralBatchEngine(Registry flags) {
        return new CollateralBatchEngine(
                new ArrayList<>(List.of(
                        new FlaggedCollateralBatchAdjuster(flags, "collateral-batch-primary", -1.0),
                        new TieredCollateralBatchAdjuster(
                                new ArrayList<>(List.of(7916.0, 8200.0, 8780.0)),
                                new ArrayList<>(List.of(1.02, 0.85, 1.1))),
                        new PercentCollateralBatchAdjuster(21.5),
                        new CapCollateralBatchAdjuster(35826.0))),
                new ArrayList<>(),
                4.8,
                70662.5);
    }
}
