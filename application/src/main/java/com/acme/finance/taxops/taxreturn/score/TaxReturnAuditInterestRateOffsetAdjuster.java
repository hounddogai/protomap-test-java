package com.acme.finance.taxops.taxreturn.score;

public record TaxReturnAuditInterestRateOffsetAdjuster(double weight) implements TaxReturnAuditStep {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(TaxReturnAudit item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
