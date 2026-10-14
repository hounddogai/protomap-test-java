package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CollateralAuditEngines {
    private CollateralAuditEngines() {}

    public static CollateralAuditEngine defaultCollateralAuditEngine(Registry flags) {
        return new CollateralAuditEngine(
                new ArrayList<>(List.of(
                        new TieredCollateralAuditAdjuster(
                                new ArrayList<>(List.of(2952.0, 5858.0, 6802.0)),
                                new ArrayList<>(List.of(0.88, 0.93, 1.0))),
                        new MinimumCollateralAuditAdjuster(26.9),
                        new PercentCollateralAuditAdjuster(-10.1),
                        new CapCollateralAuditAdjuster(2214.0),
                        new FlaggedCollateralAuditAdjuster(flags, "collateral-audit-manual", 9.9),
                        new RoundingCollateralAuditAdjuster(0.05))),
                new ArrayList<>(),
                1.6,
                56534.9);
    }
}
