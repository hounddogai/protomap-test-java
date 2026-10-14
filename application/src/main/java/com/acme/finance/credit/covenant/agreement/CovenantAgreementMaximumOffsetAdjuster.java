package com.acme.finance.credit.covenant.agreement;

public record CovenantAgreementMaximumOffsetAdjuster(double weight) implements CovenantAgreementStep {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(CovenantAgreement item, double value) {
        return value + item.getMaximum() * weight;
    }
}
