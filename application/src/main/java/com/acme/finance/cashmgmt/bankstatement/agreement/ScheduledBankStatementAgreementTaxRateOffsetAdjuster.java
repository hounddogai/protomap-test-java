package com.acme.finance.cashmgmt.bankstatement.agreement;

public record ScheduledBankStatementAgreementTaxRateOffsetAdjuster(
        double weight) implements ScheduledBankStatementAgreementModifier {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(ScheduledBankStatementAgreement item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
