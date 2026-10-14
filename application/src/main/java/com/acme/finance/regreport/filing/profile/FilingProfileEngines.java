package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingProfileEngines {
    private FilingProfileEngines() {}

    public static FilingProfileEngine defaultFilingProfileEngine(Registry flags) {
        return new FilingProfileEngine(
                new ArrayList<>(List.of(
                        new FilingProfileDurationMinutesOffsetAdjuster(0.77),
                        new UnitFilingProfileAdjuster(new HashMap<>(Map.of("retail", 0.88, "central", 1.18))),
                        new TieredFilingProfileAdjuster(
                                new ArrayList<>(List.of(5570.0, 5669.0, 7246.0)),
                                new ArrayList<>(List.of(0.96, 0.93, 0.95))),
                        new FlaggedFilingProfileAdjuster(flags, "filing-profile-manual", 9.3),
                        new PercentFilingProfileAdjuster(2.9))),
                new ArrayList<>(),
                3.1,
                72158.4);
    }
}
