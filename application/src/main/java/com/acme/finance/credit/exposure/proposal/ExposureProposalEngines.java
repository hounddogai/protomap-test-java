package com.acme.finance.credit.exposure.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ExposureProposalEngines {
    private ExposureProposalEngines() {}

    public static ExposureProposalEngine defaultExposureProposalEngine(Registry flags) {
        return new ExposureProposalEngine(
                new ArrayList<>(List.of(
                        new CapExposureProposalAdjuster(42931.0),
                        new ExposureProposalRetriesOffsetAdjuster(0.35),
                        new TieredExposureProposalAdjuster(
                                new ArrayList<>(List.of(4181.0, 5635.0)),
                                new ArrayList<>(List.of(1.05, 0.84))),
                        new FlaggedExposureProposalAdjuster(flags, "exposure-proposal-pending", 3.7))),
                new ArrayList<>(),
                3.5,
                77346.3);
    }
}
