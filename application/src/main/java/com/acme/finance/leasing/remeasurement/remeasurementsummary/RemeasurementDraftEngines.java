package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RemeasurementDraftEngines {
    private RemeasurementDraftEngines() {}

    public static RemeasurementDraftEngine defaultRemeasurementDraftEngine(Registry flags) {
        return new RemeasurementDraftEngine(
                new ArrayList<>(List.of(
                        new RemeasurementDraftUpdatedAtOffsetAdjuster(1.95),
                        new FlaggedRemeasurementDraftAdjuster(flags, "remeasurement-draft-primary", -1.0),
                        new CapRemeasurementDraftAdjuster(20352.0))),
                new ArrayList<>(),
                3.7,
                85506.0);
    }
}
