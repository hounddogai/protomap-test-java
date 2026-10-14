package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBankStatementReservationAdjuster(double step) implements BankStatementReservationFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BankStatementReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
