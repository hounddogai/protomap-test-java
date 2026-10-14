package com.acme.finance.regreport.filing.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedFilingBaselineEngines {
    private CappedFilingBaselineEngines() {}

    public static CappedFilingBaselineEngine defaultCappedFilingBaselineEngine() {
        return new CappedFilingBaselineEngine(
                new ArrayList<>(List.of(
                        new CappedFilingBaselinePrincipalOffsetAdjuster(0.98),
                        new PercentCappedFilingBaselineAdjuster(24.3),
                        new NameCappedFilingBaselineAdjuster(
                                new HashMap<>(Map.of("retail", 0.8, "central", 1.22, "online", 1.15))),
                        new MinimumCappedFilingBaselineAdjuster(15.5),
                        new TieredCappedFilingBaselineAdjuster(
                                new ArrayList<>(List.of(5202.0, 6734.0, 8826.0)),
                                new ArrayList<>(List.of(1.04, 1.06, 0.86))),
                        new RoundingCappedFilingBaselineAdjuster(0.5))),
                new ArrayList<>(),
                3.7,
                30581.7);
    }
}
