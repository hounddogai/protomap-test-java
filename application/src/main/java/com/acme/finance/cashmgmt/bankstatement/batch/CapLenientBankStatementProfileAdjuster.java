package com.acme.finance.cashmgmt.bankstatement.batch;

public record CapLenientBankStatementProfileAdjuster(double cap) implements LenientBankStatementProfileAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientBankStatementProfile item, double value) {
        return Math.min(value, cap);
    }
}
