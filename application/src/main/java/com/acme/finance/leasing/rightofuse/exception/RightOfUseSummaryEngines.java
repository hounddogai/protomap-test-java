package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RightOfUseSummaryEngines {
    private RightOfUseSummaryEngines() {}

    public static RightOfUseSummaryEngine defaultRightOfUseSummaryEngine(Registry flags) {
        return new RightOfUseSummaryEngine(
                new ArrayList<>(List.of(
                        new CountryRightOfUseSummaryAdjuster(new HashMap<>(Map.of("retail", 1.22))),
                        new MinimumRightOfUseSummaryAdjuster(13.2),
                        new PercentRightOfUseSummaryAdjuster(18.9),
                        new RoundingRightOfUseSummaryAdjuster(5.0),
                        new FlaggedRightOfUseSummaryAdjuster(flags, "right-of-use-summary-manual", -6.0),
                        new CapRightOfUseSummaryAdjuster(26416.0))),
                new ArrayList<>(),
                0.6,
                21094.7);
    }
}
