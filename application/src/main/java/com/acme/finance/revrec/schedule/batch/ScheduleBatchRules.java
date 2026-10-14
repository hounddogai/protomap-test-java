package com.acme.finance.revrec.schedule.batch;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleBatchRules {
    private ScheduleBatchRules() {}

    public static ScheduleBatchValidator defaultScheduleBatchValidator() {
        return new ScheduleBatchValidator(
                new ArrayList<>(List.of(
                        new ScheduleBatchApprovedGuardRule(3.4),
                        new ScheduleBatchRequiredLabelRule("schedule batch needs a value"),
                        new ScheduleBatchRequiredCodeRule("schedule batch needs this field"))));
    }
}
