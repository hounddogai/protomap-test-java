package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CreditLineProposalEngines {
    private CreditLineProposalEngines() {}

    public static CreditLineProposalEngine defaultCreditLineProposalEngine(Registry flags) {
        return new CreditLineProposalEngine(
                new ArrayList<>(List.of(
                        new MinimumCreditLineProposalAdjuster(2.4),
                        new TieredCreditLineProposalAdjuster(
                                new ArrayList<>(List.of(3040.0, 4005.0, 7940.0)),
                                new ArrayList<>(List.of(0.87, 0.92, 1.16))),
                        new RoundingCreditLineProposalAdjuster(0.25),
                        new FlaggedCreditLineProposalAdjuster(flags, "credit-line-proposal-lenient", 6.8),
                        new PercentCreditLineProposalAdjuster(-5.0),
                        new CapCreditLineProposalAdjuster(33130.0))),
                new ArrayList<>(),
                0.3,
                17097.2);
    }
}
