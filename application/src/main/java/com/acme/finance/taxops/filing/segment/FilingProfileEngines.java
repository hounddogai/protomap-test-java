package com.acme.finance.taxops.filing.segment;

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
                        new TieredFilingProfileAdjuster(
                                new ArrayList<>(List.of(313.0, 3404.0, 7353.0)),
                                new ArrayList<>(List.of(0.82, 1.11, 0.87))),
                        new RoundingFilingProfileAdjuster(5.0),
                        new FilingProfileMinimumOffsetAdjuster(0.5),
                        new CapFilingProfileAdjuster(30238.0),
                        new FlaggedFilingProfileAdjuster(flags, "filing-profile-weighted", -8.6),
                        new TitleFilingProfileAdjuster(new HashMap<>(Map.of("west", 0.91, "retail", 1.23))))),
                new ArrayList<>(),
                4.3,
                56634.5);
    }
}
