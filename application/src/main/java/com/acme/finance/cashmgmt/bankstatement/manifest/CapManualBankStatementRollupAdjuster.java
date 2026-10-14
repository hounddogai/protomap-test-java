package com.acme.finance.cashmgmt.bankstatement.manifest;

public record CapManualBankStatementRollupAdjuster(double cap) implements ManualBankStatementRollupModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualBankStatementRollup item, double value) {
        return Math.min(value, cap);
    }
}
