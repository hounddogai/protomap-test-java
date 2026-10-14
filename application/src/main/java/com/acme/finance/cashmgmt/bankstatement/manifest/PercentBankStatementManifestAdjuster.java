package com.acme.finance.cashmgmt.bankstatement.manifest;

public record PercentBankStatementManifestAdjuster(double percent) implements BankStatementManifestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BankStatementManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
