package com.acme.finance.fpna.scenario.allocation;

public record MinimumPrimaryScenarioAuditAdjuster(double minimum) implements PrimaryScenarioAuditModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryScenarioAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
