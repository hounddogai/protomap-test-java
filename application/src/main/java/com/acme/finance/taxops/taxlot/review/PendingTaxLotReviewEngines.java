package com.acme.finance.taxops.taxlot.review;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingTaxLotReviewEngines {
    private PendingTaxLotReviewEngines() {}

    public static PendingTaxLotReviewEngine defaultPendingTaxLotReviewEngine(Registry flags) {
        return new PendingTaxLotReviewEngine(
                new ArrayList<>(List.of(
                        new FlaggedPendingTaxLotReviewAdjuster(flags, "pending-tax-lot-review-scheduled", 4.1),
                        new ChannelPendingTaxLotReviewAdjuster(
                                new HashMap<>(Map.of("central", 1.24, "retail", 0.83, "north", 1.16))),
                        new CapPendingTaxLotReviewAdjuster(38887.0),
                        new TieredPendingTaxLotReviewAdjuster(
                                new ArrayList<>(List.of(5310.0, 9688.0)),
                                new ArrayList<>(List.of(1.2, 0.96))))),
                new ArrayList<>(),
                3.5,
                31490.3);
    }
}
