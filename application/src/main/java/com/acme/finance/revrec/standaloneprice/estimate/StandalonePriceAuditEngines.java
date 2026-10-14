package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceAuditEngines {
    private StandalonePriceAuditEngines() {}

    public static StandalonePriceAuditEngine defaultStandalonePriceAuditEngine(Registry flags) {
        return new StandalonePriceAuditEngine(
                new ArrayList<>(List.of(
                        new MinimumStandalonePriceAuditAdjuster(31.2),
                        new CapStandalonePriceAuditAdjuster(4065.0),
                        new FlaggedStandalonePriceAuditAdjuster(flags, "standalone-price-audit-rolling", 9.5),
                        new PercentStandalonePriceAuditAdjuster(-24.4),
                        new RoundingStandalonePriceAuditAdjuster(5.0),
                        new TieredStandalonePriceAuditAdjuster(
                                new ArrayList<>(List.of(1402.0, 3825.0)),
                                new ArrayList<>(List.of(1.15, 1.18))))),
                new ArrayList<>(),
                0.3,
                86872.0);
    }
}
