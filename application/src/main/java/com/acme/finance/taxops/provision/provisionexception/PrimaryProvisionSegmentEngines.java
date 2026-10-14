package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryProvisionSegmentEngines {
    private PrimaryProvisionSegmentEngines() {}

    public static PrimaryProvisionSegmentEngine defaultPrimaryProvisionSegmentEngine(Registry flags) {
        return new PrimaryProvisionSegmentEngine(
                new ArrayList<>(List.of(
                        new RoundingPrimaryProvisionSegmentAdjuster(0.25),
                        new LocalePrimaryProvisionSegmentAdjuster(new HashMap<>(Map.of("south", 0.9))),
                        new CapPrimaryProvisionSegmentAdjuster(2206.0),
                        new FlaggedPrimaryProvisionSegmentAdjuster(flags, "primary-provision-segment-capped", -6.1),
                        new PercentPrimaryProvisionSegmentAdjuster(14.5),
                        new PrimaryProvisionSegmentCreatedAtOffsetAdjuster(0.91))),
                new ArrayList<>(),
                3.8,
                2851.9);
    }
}
