package com.acme.finance.taxops.provision.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ProvisionMetricEngines {
    private ProvisionMetricEngines() {}

    public static ProvisionMetricEngine defaultProvisionMetricEngine(Registry flags) {
        return new ProvisionMetricEngine(
                new ArrayList<>(List.of(
                        new ProvisionMetricAmountOffsetAdjuster(1.75),
                        new FlaggedProvisionMetricAdjuster(flags, "provision-metric-pending", -3.5),
                        new TieredProvisionMetricAdjuster(
                                new ArrayList<>(List.of(1962.0, 5539.0)),
                                new ArrayList<>(List.of(0.83, 1.19))))),
                new ArrayList<>(),
                1.6,
                87351.6);
    }
}
