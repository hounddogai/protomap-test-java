package com.acme.finance.credit.covenant.audit;

public record ScheduledCovenantAuditFloorValueOffsetAdjuster(double weight) implements ScheduledCovenantAuditModifier {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(ScheduledCovenantAudit item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
