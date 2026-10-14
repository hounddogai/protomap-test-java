package com.acme.finance.credit.covenant.rule;

public record CovenantAuditInterestRateOffsetAdjuster(double weight) implements CovenantAuditModifier {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(CovenantAudit item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
