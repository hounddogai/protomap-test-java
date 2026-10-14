package com.acme.finance.regreport.filing.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingRequestEngines {
    private FilingRequestEngines() {}

    public static FilingRequestEngine defaultFilingRequestEngine() {
        return new FilingRequestEngine(
                new ArrayList<>(List.of(
                        new PercentFilingRequestAdjuster(21.1),
                        new MinimumFilingRequestAdjuster(37.5),
                        new CapFilingRequestAdjuster(20161.0),
                        new LabelFilingRequestAdjuster(new HashMap<>(Map.of("east", 1.0, "west", 1.22, "central", 1.36))),
                        new RoundingFilingRequestAdjuster(1.0))),
                new ArrayList<>(),
                2.9,
                21138.5);
    }
}
