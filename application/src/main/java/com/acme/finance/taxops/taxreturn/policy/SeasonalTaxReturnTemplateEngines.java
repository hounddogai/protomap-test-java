package com.acme.finance.taxops.taxreturn.policy;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalTaxReturnTemplateEngines {
    private SeasonalTaxReturnTemplateEngines() {}

    public static SeasonalTaxReturnTemplateEngine defaultSeasonalTaxReturnTemplateEngine() {
        return new SeasonalTaxReturnTemplateEngine(
                new ArrayList<>(List.of(
                        new CapSeasonalTaxReturnTemplateAdjuster(23762.0),
                        new PercentSeasonalTaxReturnTemplateAdjuster(22.6),
                        new MinimumSeasonalTaxReturnTemplateAdjuster(6.0))),
                new ArrayList<>(),
                1.3,
                51580.0);
    }
}
