package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.Map;

public record SegmentBankStatementRuleAdjuster(Map<String, Double> factors) implements BankStatementRuleFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(BankStatementRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
