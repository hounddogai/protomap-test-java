package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultStandalonePriceProposalEngines {
    private DefaultStandalonePriceProposalEngines() {}

    public static DefaultStandalonePriceProposalEngine defaultDefaultStandalonePriceProposalEngine(Registry flags) {
        return new DefaultStandalonePriceProposalEngine(
                new ArrayList<>(List.of(
                        new MinimumDefaultStandalonePriceProposalAdjuster(1.5),
                        new FlaggedDefaultStandalonePriceProposalAdjuster(
                                flags,
                                "default-standalone-price-proposal-primary",
                                8.5),
                        new RoundingDefaultStandalonePriceProposalAdjuster(0.25),
                        new RegionDefaultStandalonePriceProposalAdjuster(new HashMap<>(Map.of("central", 1.34))))),
                new ArrayList<>(),
                2.5,
                39057.2);
    }
}
