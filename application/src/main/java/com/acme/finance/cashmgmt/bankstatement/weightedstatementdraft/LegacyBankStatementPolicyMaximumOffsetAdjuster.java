package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

public record LegacyBankStatementPolicyMaximumOffsetAdjuster(
        double weight) implements LegacyBankStatementPolicyModifier {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(LegacyBankStatementPolicy item, double value) {
        return value + item.getMaximum() * weight;
    }
}
