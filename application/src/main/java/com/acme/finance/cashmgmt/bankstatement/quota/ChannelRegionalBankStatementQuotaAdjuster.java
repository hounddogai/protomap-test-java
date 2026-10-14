package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.Map;

public record ChannelRegionalBankStatementQuotaAdjuster(
        Map<String, Double> factors) implements RegionalBankStatementQuotaAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(RegionalBankStatementQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
