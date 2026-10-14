package com.acme.finance.taxops.filing.filingclaim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FilingPreferenceEngines {
    private FilingPreferenceEngines() {}

    public static FilingPreferenceEngine defaultFilingPreferenceEngine(Registry flags) {
        return new FilingPreferenceEngine(
                new ArrayList<>(List.of(
                        new FlaggedFilingPreferenceAdjuster(flags, "filing-preference-scheduled", 1.4),
                        new TieredFilingPreferenceAdjuster(
                                new ArrayList<>(List.of(532.0, 5029.0, 9890.0)),
                                new ArrayList<>(List.of(1.11, 0.82, 1.19))),
                        new CapFilingPreferenceAdjuster(7627.0))),
                new ArrayList<>(),
                0.7,
                17302.2);
    }
}
