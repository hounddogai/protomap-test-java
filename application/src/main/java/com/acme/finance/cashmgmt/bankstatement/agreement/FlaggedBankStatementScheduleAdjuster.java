package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBankStatementScheduleAdjuster(
        Registry flags,
        String flag,
        double percent) implements BankStatementScheduleModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BankStatementSchedule item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
