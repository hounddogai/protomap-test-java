package com.acme.finance.taxops.filing.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingRequestEngines {
    private FilingRequestEngines() {}

    public static FilingRequestEngine defaultFilingRequestEngine() {
        return new FilingRequestEngine(
                new ArrayList<>(List.of(
                        new CapFilingRequestAdjuster(13918.0),
                        new LocaleFilingRequestAdjuster(new HashMap<>(Map.of("online", 1.32, "retail", 1.31))),
                        new PercentFilingRequestAdjuster(17.3),
                        new MinimumFilingRequestAdjuster(48.3))),
                new ArrayList<>(),
                1.8,
                20697.8);
    }
}
