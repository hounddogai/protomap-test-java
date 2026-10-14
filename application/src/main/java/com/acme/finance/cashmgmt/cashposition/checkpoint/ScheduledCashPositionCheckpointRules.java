package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledCashPositionCheckpointRules {
    private ScheduledCashPositionCheckpointRules() {}

    public static ScheduledCashPositionCheckpointValidator defaultScheduledCashPositionCheckpointValidator() {
        return new ScheduledCashPositionCheckpointValidator(
                new ArrayList<>(List.of(
                        new ScheduledCashPositionCheckpointFloorValueRangeRule(6.5, 2616.5),
                        new ScheduledCashPositionCheckpointVersionRangeRule(255, 1000),
                        new ScheduledCashPositionCheckpointCodePrefixRule("REF"),
                        new ScheduledCashPositionCheckpointCodeLengthRule(255),
                        new ScheduledCashPositionCheckpointChannelLengthRule(32))));
    }
}
