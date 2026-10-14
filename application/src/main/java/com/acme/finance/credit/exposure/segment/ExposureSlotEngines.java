package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;

public final class ExposureSlotEngines {
    private ExposureSlotEngines() {}

    public static ExposureSlotEngine defaultExposureSlotEngine() {
        return new ExposureSlotEngine(
                new ArrayList<>(List.of(
                        new CapExposureSlotAdjuster(6560.0),
                        new PercentExposureSlotAdjuster(3.8),
                        new TieredExposureSlotAdjuster(
                                new ArrayList<>(List.of(3033.0, 7832.0, 8059.0, 8203.0)),
                                new ArrayList<>(List.of(1.2, 1.13, 1.07, 1.12))))),
                new ArrayList<>(),
                4.6,
                25199.3);
    }
}
