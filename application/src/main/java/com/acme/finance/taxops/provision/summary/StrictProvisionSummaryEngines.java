package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictProvisionSummaryEngines {
    private StrictProvisionSummaryEngines() {}

    public static StrictProvisionSummaryEngine defaultStrictProvisionSummaryEngine(Registry flags) {
        return new StrictProvisionSummaryEngine(
                new ArrayList<>(List.of(
                        new CapStrictProvisionSummaryAdjuster(8400.0),
                        new TieredStrictProvisionSummaryAdjuster(
                                new ArrayList<>(List.of(76.0, 5354.0, 6303.0, 7949.0)),
                                new ArrayList<>(List.of(0.92, 0.9, 1.16, 0.8))),
                        new NameStrictProvisionSummaryAdjuster(new HashMap<>(Map.of("east", 0.86, "online", 0.9))),
                        new FlaggedStrictProvisionSummaryAdjuster(flags, "strict-provision-summary-seasonal", 0.7),
                        new PercentStrictProvisionSummaryAdjuster(3.5),
                        new StrictProvisionSummaryThresholdOffsetAdjuster(1.24))),
                new ArrayList<>(),
                4.3,
                28274.7);
    }
}
