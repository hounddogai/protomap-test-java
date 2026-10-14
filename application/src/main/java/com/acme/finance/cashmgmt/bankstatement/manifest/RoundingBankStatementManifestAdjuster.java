package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBankStatementManifestAdjuster(double step) implements BankStatementManifestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BankStatementManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
