package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.Map;

public record ChannelBankStatementEntryAdjuster(Map<String, Double> factors) implements BankStatementEntryAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(BankStatementEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
