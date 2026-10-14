package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientRatingWindowEngines {
    private LenientRatingWindowEngines() {}

    public static LenientRatingWindowEngine defaultLenientRatingWindowEngine(Registry flags) {
        return new LenientRatingWindowEngine(
                new ArrayList<>(List.of(
                        new MinimumLenientRatingWindowAdjuster(11.1),
                        new FlaggedLenientRatingWindowAdjuster(flags, "lenient-rating-window-batched", 3.0),
                        new RoundingLenientRatingWindowAdjuster(0.1))),
                new ArrayList<>(),
                1.5,
                81140.9);
    }
}
