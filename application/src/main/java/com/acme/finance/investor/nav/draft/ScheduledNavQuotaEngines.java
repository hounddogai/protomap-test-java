package com.acme.finance.investor.nav.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledNavQuotaEngines {
    private ScheduledNavQuotaEngines() {}

    public static ScheduledNavQuotaEngine defaultScheduledNavQuotaEngine(Registry flags) {
        return new ScheduledNavQuotaEngine(
                new ArrayList<>(List.of(
                        new CountryScheduledNavQuotaAdjuster(new HashMap<>(Map.of("retail", 1.33))),
                        new ScheduledNavQuotaAmountOffsetAdjuster(1.52),
                        new FlaggedScheduledNavQuotaAdjuster(flags, "scheduled-nav-quota-strict", -6.3))),
                new ArrayList<>(),
                1.5,
                50054.9);
    }
}
