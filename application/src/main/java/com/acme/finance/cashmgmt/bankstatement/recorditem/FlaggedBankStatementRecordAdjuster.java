package com.acme.finance.cashmgmt.bankstatement.recorditem;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBankStatementRecordAdjuster(
        Registry flags,
        String flag,
        double percent) implements BankStatementRecordModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BankStatementRecord item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
