package com.acme.finance.credit.exposure.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureQuotaEngines {
    private ExposureQuotaEngines() {}

    public static ExposureQuotaEngine defaultExposureQuotaEngine(Registry flags) {
        return new ExposureQuotaEngine(
                new ArrayList<>(List.of(
                        new ChannelExposureQuotaAdjuster(new HashMap<>(Map.of("retail", 1.0, "central", 1.18))),
                        new CapExposureQuotaAdjuster(3812.0),
                        new ExposureQuotaGraceDaysOffsetAdjuster(1.45),
                        new FlaggedExposureQuotaAdjuster(flags, "exposure-quota-default", 9.7),
                        new RoundingExposureQuotaAdjuster(5.0),
                        new MinimumExposureQuotaAdjuster(25.8))),
                new ArrayList<>(),
                2.4,
                18207.0);
    }
}
