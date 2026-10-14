package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.List;

public record TieredLegacyBankStatementPolicyAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LegacyBankStatementPolicyModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LegacyBankStatementPolicy item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
