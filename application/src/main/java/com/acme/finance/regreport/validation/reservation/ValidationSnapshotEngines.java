package com.acme.finance.regreport.validation.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ValidationSnapshotEngines {
    private ValidationSnapshotEngines() {}

    public static ValidationSnapshotEngine defaultValidationSnapshotEngine() {
        return new ValidationSnapshotEngine(
                new ArrayList<>(List.of(
                        new MinimumValidationSnapshotAdjuster(14.4),
                        new PercentValidationSnapshotAdjuster(-6.1),
                        new TitleValidationSnapshotAdjuster(new HashMap<>(Map.of("east", 1.06, "retail", 0.98))))),
                new ArrayList<>(),
                1.6,
                87353.9);
    }
}
