package com.acme.finance.cashmgmt.bankstatement.audit;

public record PercentManualBankStatementGroupAdjuster(double percent) implements ManualBankStatementGroupAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualBankStatementGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
