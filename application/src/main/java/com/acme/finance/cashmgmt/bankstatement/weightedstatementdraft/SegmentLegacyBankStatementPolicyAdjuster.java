package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.Map;

public record SegmentLegacyBankStatementPolicyAdjuster(
        Map<String, Double> factors) implements LegacyBankStatementPolicyModifier {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(LegacyBankStatementPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
