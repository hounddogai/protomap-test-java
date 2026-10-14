package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWeightedPolicyBreachAssignmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements WeightedPolicyBreachAssignmentStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WeightedPolicyBreachAssignment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
