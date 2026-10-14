package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class PendingLimitBreachCheckpointRules {
    private PendingLimitBreachCheckpointRules() {}

    public static PendingLimitBreachCheckpointValidator defaultPendingLimitBreachCheckpointValidator() {
        return new PendingLimitBreachCheckpointValidator(
                new ArrayList<>(List.of(
                        new PendingLimitBreachCheckpointDurationMinutesRangeRule(1000, 3600),
                        new PendingLimitBreachCheckpointTenorDaysRangeRule(80, 80),
                        new PendingLimitBreachCheckpointContactEmailLengthRule(3600),
                        new PendingLimitBreachCheckpointLabelLengthRule(80),
                        new PendingLimitBreachCheckpointRequiredLabelRule("pending limit breach checkpoint needs this field"))));
    }
}
