package com.acme.finance.cashmgmt.bankstatement.agreement;

public record PercentBankStatementScheduleAdjuster(double percent) implements BankStatementScheduleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BankStatementSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
