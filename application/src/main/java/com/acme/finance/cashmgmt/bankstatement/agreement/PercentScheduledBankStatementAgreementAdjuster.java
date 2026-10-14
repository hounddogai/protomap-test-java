package com.acme.finance.cashmgmt.bankstatement.agreement;

public record PercentScheduledBankStatementAgreementAdjuster(
        double percent) implements ScheduledBankStatementAgreementModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledBankStatementAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
