package com.acme.finance.cashmgmt.bankstatement.rollup;

public record PercentBankStatementReservationAdjuster(double percent) implements BankStatementReservationFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BankStatementReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
