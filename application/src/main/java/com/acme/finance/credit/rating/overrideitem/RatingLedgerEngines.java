package com.acme.finance.credit.rating.overrideitem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RatingLedgerEngines {
    private RatingLedgerEngines() {}

    public static RatingLedgerEngine defaultRatingLedgerEngine(Registry flags) {
        return new RatingLedgerEngine(
                new ArrayList<>(List.of(
                        new CapRatingLedgerAdjuster(27927.0),
                        new RatingLedgerThresholdOffsetAdjuster(1.3),
                        new FlaggedRatingLedgerAdjuster(flags, "rating-ledger-pending", -9.4),
                        new TieredRatingLedgerAdjuster(
                                new ArrayList<>(List.of(5115.0, 8425.0, 8487.0)),
                                new ArrayList<>(List.of(1.17, 1.13, 0.88))))),
                new ArrayList<>(),
                5.0,
                29616.9);
    }
}
