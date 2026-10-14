package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBankStatementReservationAdjuster(
        Registry flags,
        String flag,
        double percent) implements BankStatementReservationFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BankStatementReservation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
