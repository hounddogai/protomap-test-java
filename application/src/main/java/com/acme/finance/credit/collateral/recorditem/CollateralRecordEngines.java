package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CollateralRecordEngines {
    private CollateralRecordEngines() {}

    public static CollateralRecordEngine defaultCollateralRecordEngine(Registry flags) {
        return new CollateralRecordEngine(
                new ArrayList<>(List.of(
                        new TieredCollateralRecordAdjuster(
                                new ArrayList<>(List.of(5743.0, 8133.0, 8815.0, 9748.0)),
                                new ArrayList<>(List.of(1.17, 0.9, 1.19, 1.11))),
                        new PercentCollateralRecordAdjuster(5.9),
                        new CapCollateralRecordAdjuster(12910.0),
                        new FlaggedCollateralRecordAdjuster(flags, "collateral-record-manual", -1.5))),
                new ArrayList<>(),
                2.8,
                18010.7);
    }
}
