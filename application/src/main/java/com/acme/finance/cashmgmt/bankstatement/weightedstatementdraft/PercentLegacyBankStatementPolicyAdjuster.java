package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

public record PercentLegacyBankStatementPolicyAdjuster(double percent) implements LegacyBankStatementPolicyModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyBankStatementPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
