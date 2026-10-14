package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.Map;

public record SegmentBankStatementVarianceAdjuster(Map<String, Double> factors) implements BankStatementVarianceStep {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(BankStatementVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
