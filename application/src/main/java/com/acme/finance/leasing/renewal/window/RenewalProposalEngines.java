package com.acme.finance.leasing.renewal.window;

import java.util.ArrayList;
import java.util.List;

public final class RenewalProposalEngines {
    private RenewalProposalEngines() {}

    public static RenewalProposalEngine defaultRenewalProposalEngine() {
        return new RenewalProposalEngine(
                new ArrayList<>(List.of(
                        new RoundingRenewalProposalAdjuster(0.5),
                        new PercentRenewalProposalAdjuster(-23.8),
                        new CapRenewalProposalAdjuster(6557.0))),
                new ArrayList<>(),
                2.9,
                27458.5);
    }
}
