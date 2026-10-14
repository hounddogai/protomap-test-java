package com.acme.finance.regreport.filing.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictFilingRequestEngines {
    private StrictFilingRequestEngines() {}

    public static StrictFilingRequestEngine defaultStrictFilingRequestEngine() {
        return new StrictFilingRequestEngine(
                new ArrayList<>(List.of(
                        new PercentStrictFilingRequestAdjuster(-21.4),
                        new RoundingStrictFilingRequestAdjuster(0.05),
                        new CapStrictFilingRequestAdjuster(38487.0),
                        new TitleStrictFilingRequestAdjuster(new HashMap<>(Map.of("east", 1.03, "online", 1.01))))),
                new ArrayList<>(),
                2.9,
                57804.8);
    }
}
