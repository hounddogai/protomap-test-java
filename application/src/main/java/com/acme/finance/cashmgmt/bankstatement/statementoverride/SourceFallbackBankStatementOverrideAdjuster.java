package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.Map;

public record SourceFallbackBankStatementOverrideAdjuster(
        Map<String, Double> factors) implements FallbackBankStatementOverrideStep {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(FallbackBankStatementOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
