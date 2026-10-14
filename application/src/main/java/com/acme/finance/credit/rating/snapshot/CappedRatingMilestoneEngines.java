package com.acme.finance.credit.rating.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedRatingMilestoneEngines {
    private CappedRatingMilestoneEngines() {}

    public static CappedRatingMilestoneEngine defaultCappedRatingMilestoneEngine(Registry flags) {
        return new CappedRatingMilestoneEngine(
                new ArrayList<>(List.of(
                        new RoundingCappedRatingMilestoneAdjuster(0.1),
                        new CapCappedRatingMilestoneAdjuster(48671.0),
                        new FlaggedCappedRatingMilestoneAdjuster(flags, "capped-rating-milestone-primary", -4.4))),
                new ArrayList<>(),
                4.1,
                45043.3);
    }
}
