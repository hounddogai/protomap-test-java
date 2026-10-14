package com.acme.finance.revrec.contract.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedContractAssignmentWorkflows {
    private WeightedContractAssignmentWorkflows() {}

    public static WeightedContractAssignmentManager newWeightedContractAssignmentManager(WeightedContractAssignmentStore store, Clock clock) {
        return new WeightedContractAssignmentManager(
                store,
                WeightedContractAssignmentRules.defaultWeightedContractAssignmentValidator(),
                clock,
                new ArrayList<>(),
                WeightedContractAssignmentEngines.defaultWeightedContractAssignmentEngine());
    }
}
