package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FilingSegmentEngines {
    private FilingSegmentEngines() {}

    public static FilingSegmentEngine defaultFilingSegmentEngine(Registry flags) {
        return new FilingSegmentEngine(
                new ArrayList<>(List.of(
                        new PercentFilingSegmentAdjuster(13.9),
                        new CapFilingSegmentAdjuster(28400.0),
                        new TieredFilingSegmentAdjuster(
                                new ArrayList<>(List.of(229.0, 3191.0, 4342.0, 5237.0)),
                                new ArrayList<>(List.of(0.83, 0.89, 1.15, 1.11))),
                        new RoundingFilingSegmentAdjuster(5.0),
                        new FlaggedFilingSegmentAdjuster(flags, "filing-segment-scheduled", -3.3))),
                new ArrayList<>(),
                3.2,
                88968.5);
    }
}
