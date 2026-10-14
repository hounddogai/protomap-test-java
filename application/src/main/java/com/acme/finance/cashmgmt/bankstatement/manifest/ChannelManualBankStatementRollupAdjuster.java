package com.acme.finance.cashmgmt.bankstatement.manifest;

import java.util.Map;

public record ChannelManualBankStatementRollupAdjuster(
        Map<String, Double> factors) implements ManualBankStatementRollupModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(ManualBankStatementRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
