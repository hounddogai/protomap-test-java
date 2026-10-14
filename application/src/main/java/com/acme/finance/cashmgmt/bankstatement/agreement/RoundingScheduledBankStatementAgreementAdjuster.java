package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledBankStatementAgreementAdjuster(
        double step) implements ScheduledBankStatementAgreementModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledBankStatementAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
