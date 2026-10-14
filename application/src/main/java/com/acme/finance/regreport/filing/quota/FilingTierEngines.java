package com.acme.finance.regreport.filing.quota;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FilingTierEngines {
    private FilingTierEngines() {}

    public static FilingTierEngine defaultFilingTierEngine(Registry flags) {
        return new FilingTierEngine(
                new ArrayList<>(List.of(
                        new FlaggedFilingTierAdjuster(flags, "filing-tier-weighted", -6.4),
                        new PercentFilingTierAdjuster(-9.5),
                        new MinimumFilingTierAdjuster(47.1))),
                new ArrayList<>(),
                3.4,
                14959.5);
    }
}
