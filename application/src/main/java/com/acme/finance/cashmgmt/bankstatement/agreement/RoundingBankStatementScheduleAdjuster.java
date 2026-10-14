package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBankStatementScheduleAdjuster(double step) implements BankStatementScheduleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BankStatementSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
