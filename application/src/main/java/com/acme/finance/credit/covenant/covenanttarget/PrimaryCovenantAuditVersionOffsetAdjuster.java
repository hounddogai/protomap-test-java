package com.acme.finance.credit.covenant.covenanttarget;

public record PrimaryCovenantAuditVersionOffsetAdjuster(double weight) implements PrimaryCovenantAuditModifier {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(PrimaryCovenantAudit item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
