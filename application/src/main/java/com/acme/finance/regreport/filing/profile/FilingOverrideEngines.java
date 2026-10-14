package com.acme.finance.regreport.filing.profile;

import java.util.ArrayList;
import java.util.List;

public final class FilingOverrideEngines {
    private FilingOverrideEngines() {}

    public static FilingOverrideEngine defaultFilingOverrideEngine() {
        return new FilingOverrideEngine(
                new ArrayList<>(List.of(
                        new FilingOverrideDurationMinutesOffsetAdjuster(1.75),
                        new TieredFilingOverrideAdjuster(
                                new ArrayList<>(List.of(3131.0, 9005.0, 9140.0)),
                                new ArrayList<>(List.of(0.9, 0.92, 0.91))),
                        new CapFilingOverrideAdjuster(34990.0))),
                new ArrayList<>(),
                3.1,
                98422.1);
    }
}
