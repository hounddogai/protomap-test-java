package com.acme.finance.credit.exposure.exposuresegment;

import java.util.ArrayList;
import java.util.List;

public final class ExposureAssignmentEngines {
    private ExposureAssignmentEngines() {}

    public static ExposureAssignmentEngine defaultExposureAssignmentEngine() {
        return new ExposureAssignmentEngine(
                new ArrayList<>(List.of(
                        new MinimumExposureAssignmentAdjuster(35.5),
                        new TieredExposureAssignmentAdjuster(
                                new ArrayList<>(List.of(9409.0, 9643.0)),
                                new ArrayList<>(List.of(1.15, 0.89))),
                        new PercentExposureAssignmentAdjuster(-6.2))),
                new ArrayList<>(),
                0.8,
                60166.9);
    }
}
