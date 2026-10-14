package com.acme.finance.taxops.filing.filingmanifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingAssignmentEngines {
    private FilingAssignmentEngines() {}

    public static FilingAssignmentEngine defaultFilingAssignmentEngine() {
        return new FilingAssignmentEngine(
                new ArrayList<>(List.of(
                        new TitleFilingAssignmentAdjuster(new HashMap<>(Map.of("north", 0.96, "retail", 0.78))),
                        new RoundingFilingAssignmentAdjuster(0.05),
                        new FilingAssignmentAttemptsOffsetAdjuster(0.83),
                        new PercentFilingAssignmentAdjuster(-3.8))),
                new ArrayList<>(),
                1.1,
                99507.6);
    }
}
