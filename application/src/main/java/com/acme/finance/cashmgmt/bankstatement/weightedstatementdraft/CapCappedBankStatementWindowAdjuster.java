package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

public record CapCappedBankStatementWindowAdjuster(double cap) implements CappedBankStatementWindowFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedBankStatementWindow item, double value) {
        return Math.min(value, cap);
    }
}
