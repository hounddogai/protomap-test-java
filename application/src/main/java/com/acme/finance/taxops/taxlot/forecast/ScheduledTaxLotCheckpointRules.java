package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledTaxLotCheckpointRules {
    private ScheduledTaxLotCheckpointRules() {}

    public static ScheduledTaxLotCheckpointValidator defaultScheduledTaxLotCheckpointValidator() {
        return new ScheduledTaxLotCheckpointValidator(
                new ArrayList<>(List.of(
                        new ScheduledTaxLotCheckpointPinnedGuardRule(255),
                        new ScheduledTaxLotCheckpointDurationMinutesRangeRule(32, 86400),
                        new ScheduledTaxLotCheckpointExternalRefLengthRule(120),
                        new ScheduledTaxLotCheckpointCodeLengthRule(32))));
    }
}
