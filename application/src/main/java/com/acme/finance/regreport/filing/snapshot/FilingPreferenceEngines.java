package com.acme.finance.regreport.filing.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingPreferenceEngines {
    private FilingPreferenceEngines() {}

    public static FilingPreferenceEngine defaultFilingPreferenceEngine(Registry flags) {
        return new FilingPreferenceEngine(
                new ArrayList<>(List.of(
                        new MinimumFilingPreferenceAdjuster(31.9),
                        new CountryFilingPreferenceAdjuster(new HashMap<>(Map.of("online", 1.09))),
                        new CapFilingPreferenceAdjuster(4829.0),
                        new FlaggedFilingPreferenceAdjuster(flags, "filing-preference-manual", -3.4),
                        new PercentFilingPreferenceAdjuster(-24.0))),
                new ArrayList<>(),
                5.0,
                57062.7);
    }
}
