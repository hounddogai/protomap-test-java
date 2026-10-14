package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DriverProposalEngines {
    private DriverProposalEngines() {}

    public static DriverProposalEngine defaultDriverProposalEngine(Registry flags) {
        return new DriverProposalEngine(
                new ArrayList<>(List.of(
                        new FlaggedDriverProposalAdjuster(flags, "driver-proposal-capped", 2.8),
                        new MinimumDriverProposalAdjuster(16.1),
                        new RoundingDriverProposalAdjuster(0.1),
                        new DriverProposalRateOffsetAdjuster(0.69),
                        new TieredDriverProposalAdjuster(
                                new ArrayList<>(List.of(279.0, 772.0, 6779.0, 7774.0)),
                                new ArrayList<>(List.of(1.12, 0.95, 1.2, 1.11))),
                        new PercentDriverProposalAdjuster(-3.8))),
                new ArrayList<>(),
                3.9,
                32900.5);
    }
}
