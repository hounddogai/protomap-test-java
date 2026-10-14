package com.acme.finance.regreport.filing.audit;

public record FilingAuditDurationMinutesOffsetAdjuster(double weight) implements FilingAuditAdjuster {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(FilingAudit item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
