package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

public record MinimumLegacyBankStatementPolicyAdjuster(double minimum) implements LegacyBankStatementPolicyModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyBankStatementPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
