package com.acme.finance.revrec.standaloneprice.pricequota;

import java.util.ArrayList;
import java.util.List;

public final class RegionalStandalonePriceSummaryEngines {
    private RegionalStandalonePriceSummaryEngines() {}

    public static RegionalStandalonePriceSummaryEngine defaultRegionalStandalonePriceSummaryEngine() {
        return new RegionalStandalonePriceSummaryEngine(
                new ArrayList<>(List.of(
                        new RoundingRegionalStandalonePriceSummaryAdjuster(0.1),
                        new CapRegionalStandalonePriceSummaryAdjuster(47866.0),
                        new MinimumRegionalStandalonePriceSummaryAdjuster(33.7))),
                new ArrayList<>(),
                4.8,
                68931.0);
    }
}
