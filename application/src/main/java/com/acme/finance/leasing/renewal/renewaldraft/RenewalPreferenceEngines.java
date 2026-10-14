package com.acme.finance.leasing.renewal.renewaldraft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RenewalPreferenceEngines {
    private RenewalPreferenceEngines() {}

    public static RenewalPreferenceEngine defaultRenewalPreferenceEngine(Registry flags) {
        return new RenewalPreferenceEngine(
                new ArrayList<>(List.of(
                        new RegionRenewalPreferenceAdjuster(new HashMap<>(Map.of("north", 1.33))),
                        new PercentRenewalPreferenceAdjuster(18.6),
                        new FlaggedRenewalPreferenceAdjuster(flags, "renewal-preference-primary", 3.4))),
                new ArrayList<>(),
                0.9,
                49830.6);
    }
}
