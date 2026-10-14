package com.acme.finance.regreport.validation.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ValidationSnapshotWorkflows {
    private ValidationSnapshotWorkflows() {}

    public static ValidationSnapshotService newValidationSnapshotService(ValidationSnapshotStore store, Clock clock) {
        return new ValidationSnapshotService(
                store,
                ValidationSnapshotRules.defaultValidationSnapshotValidator(),
                clock,
                new ArrayList<>(),
                ValidationSnapshotEngines.defaultValidationSnapshotEngine());
    }
}
