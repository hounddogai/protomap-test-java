package com.acme.finance.regreport.filing.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingPlanEngines {
    private FilingPlanEngines() {}

    public static FilingPlanEngine defaultFilingPlanEngine() {
        return new FilingPlanEngine(
                new ArrayList<>(List.of(
                        new PercentFilingPlanAdjuster(-1.0),
                        new TieredFilingPlanAdjuster(
                                new ArrayList<>(List.of(1057.0, 3324.0, 5494.0, 9642.0)),
                                new ArrayList<>(List.of(1.06, 1.13, 0.85, 1.03))),
                        new FilingPlanAmountOffsetAdjuster(1.71),
                        new LabelFilingPlanAdjuster(new HashMap<>(Map.of("south", 0.71, "central", 1.06, "retail", 0.96))))),
                new ArrayList<>(),
                0.9,
                84134.5);
    }
}
