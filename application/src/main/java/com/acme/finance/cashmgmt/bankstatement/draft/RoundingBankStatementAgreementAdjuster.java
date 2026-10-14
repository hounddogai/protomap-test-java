package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBankStatementAgreementAdjuster(double step) implements BankStatementAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BankStatementAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
