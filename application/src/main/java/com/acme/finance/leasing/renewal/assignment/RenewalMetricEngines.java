package com.acme.finance.leasing.renewal.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RenewalMetricEngines {
    private RenewalMetricEngines() {}

    public static RenewalMetricEngine defaultRenewalMetricEngine(Registry flags) {
        return new RenewalMetricEngine(
                new ArrayList<>(List.of(
                        new CapRenewalMetricAdjuster(24980.0),
                        new PercentRenewalMetricAdjuster(-1.8),
                        new TieredRenewalMetricAdjuster(
                                new ArrayList<>(List.of(2536.0, 3062.0, 4482.0, 9056.0)),
                                new ArrayList<>(List.of(0.98, 0.81, 1.06, 1.18))),
                        new MinimumRenewalMetricAdjuster(22.1),
                        new FlaggedRenewalMetricAdjuster(flags, "renewal-metric-adaptive", 6.5))),
                new ArrayList<>(),
                2.6,
                22898.6);
    }
}
