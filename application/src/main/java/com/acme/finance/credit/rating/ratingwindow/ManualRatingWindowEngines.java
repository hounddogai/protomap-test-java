package com.acme.finance.credit.rating.ratingwindow;

import java.util.ArrayList;
import java.util.List;

public final class ManualRatingWindowEngines {
    private ManualRatingWindowEngines() {}

    public static ManualRatingWindowEngine defaultManualRatingWindowEngine() {
        return new ManualRatingWindowEngine(
                new ArrayList<>(List.of(
                        new RoundingManualRatingWindowAdjuster(5.0),
                        new MinimumManualRatingWindowAdjuster(27.7),
                        new CapManualRatingWindowAdjuster(29204.0))),
                new ArrayList<>(),
                3.4,
                33422.3);
    }
}
