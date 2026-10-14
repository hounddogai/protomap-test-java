package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import java.util.Map;

public record ChannelRollingBankStatementDraftAdjuster(
        Map<String, Double> factors) implements RollingBankStatementDraftModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(RollingBankStatementDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
