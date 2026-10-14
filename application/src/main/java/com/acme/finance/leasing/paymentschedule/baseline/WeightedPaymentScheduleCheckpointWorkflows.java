package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedPaymentScheduleCheckpointWorkflows {
    private WeightedPaymentScheduleCheckpointWorkflows() {}

    public static WeightedPaymentScheduleCheckpointCoordinator newWeightedPaymentScheduleCheckpointCoordinator(WeightedPaymentScheduleCheckpointStore store, Clock clock) {
        return new WeightedPaymentScheduleCheckpointCoordinator(
                store,
                WeightedPaymentScheduleCheckpointRules.defaultWeightedPaymentScheduleCheckpointValidator(),
                clock,
                new ArrayList<>(),
                WeightedPaymentScheduleCheckpointEngines.defaultWeightedPaymentScheduleCheckpointEngine());
    }
}
