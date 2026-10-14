package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPendingBankStatementEstimateAdjuster(
        Registry flags,
        String flag,
        double percent) implements PendingBankStatementEstimateStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PendingBankStatementEstimate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
