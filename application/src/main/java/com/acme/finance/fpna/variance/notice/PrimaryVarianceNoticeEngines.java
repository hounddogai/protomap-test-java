package com.acme.finance.fpna.variance.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryVarianceNoticeEngines {
    private PrimaryVarianceNoticeEngines() {}

    public static PrimaryVarianceNoticeEngine defaultPrimaryVarianceNoticeEngine(Registry flags) {
        return new PrimaryVarianceNoticeEngine(
                new ArrayList<>(List.of(
                        new CapPrimaryVarianceNoticeAdjuster(4773.0),
                        new SourcePrimaryVarianceNoticeAdjuster(new HashMap<>(Map.of("central", 0.71))),
                        new FlaggedPrimaryVarianceNoticeAdjuster(flags, "primary-variance-notice-scheduled", 3.2),
                        new PercentPrimaryVarianceNoticeAdjuster(-1.7))),
                new ArrayList<>(),
                1.4,
                51223.6);
    }
}
