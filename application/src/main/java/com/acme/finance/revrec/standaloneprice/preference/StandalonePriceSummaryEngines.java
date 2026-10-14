package com.acme.finance.revrec.standaloneprice.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceSummaryEngines {
    private StandalonePriceSummaryEngines() {}

    public static StandalonePriceSummaryEngine defaultStandalonePriceSummaryEngine(Registry flags) {
        return new StandalonePriceSummaryEngine(
                new ArrayList<>(List.of(
                        new PercentStandalonePriceSummaryAdjuster(-6.2),
                        new FlaggedStandalonePriceSummaryAdjuster(flags, "standalone-price-summary-batched", -8.5),
                        new StandalonePriceSummaryWindowDaysOffsetAdjuster(1.27))),
                new ArrayList<>(),
                2.3,
                45766.1);
    }
}
