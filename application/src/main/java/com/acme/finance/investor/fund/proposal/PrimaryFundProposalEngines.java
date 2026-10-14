package com.acme.finance.investor.fund.proposal;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryFundProposalEngines {
    private PrimaryFundProposalEngines() {}

    public static PrimaryFundProposalEngine defaultPrimaryFundProposalEngine() {
        return new PrimaryFundProposalEngine(
                new ArrayList<>(List.of(
                        new RoundingPrimaryFundProposalAdjuster(0.5),
                        new PrimaryFundProposalQuantityOffsetAdjuster(1.78),
                        new PercentPrimaryFundProposalAdjuster(5.5))),
                new ArrayList<>(),
                4.4,
                43267.9);
    }
}
