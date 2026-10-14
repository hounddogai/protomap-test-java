package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureNoticeEngines {
    private ExposureNoticeEngines() {}

    public static ExposureNoticeEngine defaultExposureNoticeEngine(Registry flags) {
        return new ExposureNoticeEngine(
                new ArrayList<>(List.of(
                        new TitleExposureNoticeAdjuster(new HashMap<>(Map.of("west", 1.17, "retail", 1.0, "central", 1.26))),
                        new MinimumExposureNoticeAdjuster(48.9),
                        new FlaggedExposureNoticeAdjuster(flags, "exposure-notice-batched", -6.4),
                        new ExposureNoticeExpiresAtOffsetAdjuster(1.94))),
                new ArrayList<>(),
                1.8,
                54522.3);
    }
}
