package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureAdjustmentEngines {
    private ExposureAdjustmentEngines() {}

    public static ExposureAdjustmentEngine defaultExposureAdjustmentEngine() {
        return new ExposureAdjustmentEngine(
                new ArrayList<>(List.of(
                        new PercentExposureAdjustmentAdjuster(-13.3),
                        new ExposureAdjustmentApprovalLimitOffsetAdjuster(1.91),
                        new TitleExposureAdjustmentAdjuster(new HashMap<>(Map.of("south", 1.4, "retail", 1.27))))),
                new ArrayList<>(),
                0.5,
                86405.1);
    }
}
