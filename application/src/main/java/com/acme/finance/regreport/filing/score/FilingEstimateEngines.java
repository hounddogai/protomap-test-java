package com.acme.finance.regreport.filing.score;

import java.util.ArrayList;
import java.util.List;

public final class FilingEstimateEngines {
    private FilingEstimateEngines() {}

    public static FilingEstimateEngine defaultFilingEstimateEngine() {
        return new FilingEstimateEngine(
                new ArrayList<>(List.of(
                        new TieredFilingEstimateAdjuster(
                                new ArrayList<>(List.of(3553.0, 5236.0, 6655.0, 7768.0)),
                                new ArrayList<>(List.of(1.04, 1.0, 0.83, 0.84))),
                        new PercentFilingEstimateAdjuster(22.4),
                        new RoundingFilingEstimateAdjuster(0.5),
                        new CapFilingEstimateAdjuster(31696.0))),
                new ArrayList<>(),
                4.1,
                20802.1);
    }
}
