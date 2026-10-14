package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ProvisionSegmentEngines {
    private ProvisionSegmentEngines() {}

    public static ProvisionSegmentEngine defaultProvisionSegmentEngine(Registry flags) {
        return new ProvisionSegmentEngine(
                new ArrayList<>(List.of(
                        new MinimumProvisionSegmentAdjuster(29.7),
                        new FlaggedProvisionSegmentAdjuster(flags, "provision-segment-pending", 3.1),
                        new RoundingProvisionSegmentAdjuster(1.0))),
                new ArrayList<>(),
                1.1,
                77044.2);
    }
}
