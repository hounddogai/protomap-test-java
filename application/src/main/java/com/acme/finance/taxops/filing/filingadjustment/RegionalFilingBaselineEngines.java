package com.acme.finance.taxops.filing.filingadjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalFilingBaselineEngines {
    private RegionalFilingBaselineEngines() {}

    public static RegionalFilingBaselineEngine defaultRegionalFilingBaselineEngine(Registry flags) {
        return new RegionalFilingBaselineEngine(
                new ArrayList<>(List.of(
                        new CategoryRegionalFilingBaselineAdjuster(new HashMap<>(Map.of("central", 1.35, "south", 1.17))),
                        new RoundingRegionalFilingBaselineAdjuster(0.25),
                        new FlaggedRegionalFilingBaselineAdjuster(flags, "regional-filing-baseline-manual", 7.4),
                        new RegionalFilingBaselinePrincipalOffsetAdjuster(1.75))),
                new ArrayList<>(),
                1.1,
                49829.7);
    }
}
