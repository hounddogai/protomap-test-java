package com.acme.finance.taxops.filing.filingclaim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingDraftEngines {
    private FilingDraftEngines() {}

    public static FilingDraftEngine defaultFilingDraftEngine() {
        return new FilingDraftEngine(
                new ArrayList<>(List.of(
                        new LocaleFilingDraftAdjuster(new HashMap<>(Map.of("south", 1.05))),
                        new RoundingFilingDraftAdjuster(0.05),
                        new PercentFilingDraftAdjuster(3.8),
                        new MinimumFilingDraftAdjuster(25.9))),
                new ArrayList<>(),
                0.6,
                8977.5);
    }
}
