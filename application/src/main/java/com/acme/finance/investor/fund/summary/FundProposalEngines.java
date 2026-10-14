package com.acme.finance.investor.fund.summary;

import java.util.ArrayList;
import java.util.List;

public final class FundProposalEngines {
    private FundProposalEngines() {}

    public static FundProposalEngine defaultFundProposalEngine() {
        return new FundProposalEngine(
                new ArrayList<>(List.of(
                        new CapFundProposalAdjuster(28203.0),
                        new PercentFundProposalAdjuster(-0.9),
                        new RoundingFundProposalAdjuster(0.25))),
                new ArrayList<>(),
                1.2,
                68723.0);
    }
}
