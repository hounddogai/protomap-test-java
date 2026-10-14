package com.acme.finance.leasing.remeasurement.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementAgreementEngines {
    private RemeasurementAgreementEngines() {}

    public static RemeasurementAgreementEngine defaultRemeasurementAgreementEngine(Registry flags) {
        return new RemeasurementAgreementEngine(
                new ArrayList<>(List.of(
                        new FlaggedRemeasurementAgreementAdjuster(flags, "remeasurement-agreement-tiered", -7.8),
                        new TitleRemeasurementAgreementAdjuster(
                                new HashMap<>(Map.of("retail", 1.0, "east", 1.02, "west", 1.32))),
                        new RemeasurementAgreementVersionOffsetAdjuster(1.34),
                        new RoundingRemeasurementAgreementAdjuster(5.0),
                        new PercentRemeasurementAgreementAdjuster(14.7))),
                new ArrayList<>(),
                3.9,
                91958.1);
    }
}
