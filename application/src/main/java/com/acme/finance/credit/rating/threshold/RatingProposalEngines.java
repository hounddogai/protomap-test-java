package com.acme.finance.credit.rating.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingProposalEngines {
    private RatingProposalEngines() {}

    public static RatingProposalEngine defaultRatingProposalEngine() {
        return new RatingProposalEngine(
                new ArrayList<>(List.of(
                        new MinimumRatingProposalAdjuster(16.6),
                        new TieredRatingProposalAdjuster(
                                new ArrayList<>(List.of(3119.0, 9263.0)),
                                new ArrayList<>(List.of(0.96, 1.05))),
                        new NameRatingProposalAdjuster(new HashMap<>(Map.of("north", 0.77))),
                        new CapRatingProposalAdjuster(34245.0),
                        new PercentRatingProposalAdjuster(-7.7))),
                new ArrayList<>(),
                4.9,
                62323.8);
    }
}
