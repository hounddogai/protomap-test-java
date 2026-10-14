package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RenewalSummaryEngines {
    private RenewalSummaryEngines() {}

    public static RenewalSummaryEngine defaultRenewalSummaryEngine(Registry flags) {
        return new RenewalSummaryEngine(
                new ArrayList<>(List.of(
                        new FlaggedRenewalSummaryAdjuster(flags, "renewal-summary-fallback", 8.2),
                        new NameRenewalSummaryAdjuster(new HashMap<>(Map.of("online", 0.89, "north", 0.84))),
                        new RenewalSummaryAttemptsOffsetAdjuster(1.52),
                        new RoundingRenewalSummaryAdjuster(1.0),
                        new MinimumRenewalSummaryAdjuster(6.1))),
                new ArrayList<>(),
                1.3,
                8188.2);
    }
}
