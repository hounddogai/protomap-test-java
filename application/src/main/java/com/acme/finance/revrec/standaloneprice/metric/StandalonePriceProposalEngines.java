package com.acme.finance.revrec.standaloneprice.metric;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceProposalEngines {
    private StandalonePriceProposalEngines() {}

    public static StandalonePriceProposalEngine defaultStandalonePriceProposalEngine() {
        return new StandalonePriceProposalEngine(
                new ArrayList<>(List.of(
                        new CapStandalonePriceProposalAdjuster(36840.0),
                        new StandalonePriceProposalAmountOffsetAdjuster(1.17),
                        new PercentStandalonePriceProposalAdjuster(-14.6))),
                new ArrayList<>(),
                0.9,
                52155.5);
    }
}
