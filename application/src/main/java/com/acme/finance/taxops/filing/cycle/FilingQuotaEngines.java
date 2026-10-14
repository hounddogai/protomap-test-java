package com.acme.finance.taxops.filing.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingQuotaEngines {
    private FilingQuotaEngines() {}

    public static FilingQuotaEngine defaultFilingQuotaEngine(Registry flags) {
        return new FilingQuotaEngine(
                new ArrayList<>(List.of(
                        new RoundingFilingQuotaAdjuster(0.25),
                        new MinimumFilingQuotaAdjuster(25.4),
                        new LocaleFilingQuotaAdjuster(new HashMap<>(Map.of("central", 1.23, "retail", 1.13))),
                        new FlaggedFilingQuotaAdjuster(flags, "filing-quota-tiered", -3.8))),
                new ArrayList<>(),
                1.5,
                18693.6);
    }
}
