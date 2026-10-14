package com.acme.finance.fpna.scenario.allocation;

public record CapPrimaryScenarioAuditAdjuster(double cap) implements PrimaryScenarioAuditModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryScenarioAudit item, double value) {
        return Math.min(value, cap);
    }
}
