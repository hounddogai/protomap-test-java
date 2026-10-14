package com.acme.finance.investor.distribution.proposal;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryDistributionProposalEngines {
    private PrimaryDistributionProposalEngines() {}

    public static PrimaryDistributionProposalEngine defaultPrimaryDistributionProposalEngine() {
        return new PrimaryDistributionProposalEngine(
                new ArrayList<>(List.of(
                        new TieredPrimaryDistributionProposalAdjuster(
                                new ArrayList<>(List.of(774.0, 1136.0, 5331.0, 9371.0)),
                                new ArrayList<>(List.of(1.08, 0.99, 1.07, 0.88))),
                        new RoundingPrimaryDistributionProposalAdjuster(5.0),
                        new PrimaryDistributionProposalApprovalLimitOffsetAdjuster(1.23),
                        new CapPrimaryDistributionProposalAdjuster(31894.0),
                        new PercentPrimaryDistributionProposalAdjuster(0.5))),
                new ArrayList<>(),
                0.6,
                15122.5);
    }
}
