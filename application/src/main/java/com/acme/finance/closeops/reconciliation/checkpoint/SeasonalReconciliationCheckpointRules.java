package com.acme.finance.closeops.reconciliation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalReconciliationCheckpointRules {
    private SeasonalReconciliationCheckpointRules() {}

    public static SeasonalReconciliationCheckpointValidator defaultSeasonalReconciliationCheckpointValidator() {
        return new SeasonalReconciliationCheckpointValidator(
                new ArrayList<>(List.of(
                        new SeasonalReconciliationCheckpointSegmentLengthRule(80),
                        new SeasonalReconciliationCheckpointCodePrefixRule("X"),
                        new SeasonalReconciliationCheckpointCodeLengthRule(120),
                        new SeasonalReconciliationCheckpointBookingDateRangeRule(32, 32),
                        new SeasonalReconciliationCheckpointNameLengthRule(16))));
    }
}
