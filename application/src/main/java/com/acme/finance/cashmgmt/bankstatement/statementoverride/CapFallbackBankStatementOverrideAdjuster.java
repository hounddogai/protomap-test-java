package com.acme.finance.cashmgmt.bankstatement.statementoverride;

public record CapFallbackBankStatementOverrideAdjuster(double cap) implements FallbackBankStatementOverrideStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackBankStatementOverride item, double value) {
        return Math.min(value, cap);
    }
}
