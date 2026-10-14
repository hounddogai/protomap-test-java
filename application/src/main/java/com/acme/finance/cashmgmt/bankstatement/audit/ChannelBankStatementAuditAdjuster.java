package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.Map;

public record ChannelBankStatementAuditAdjuster(Map<String, Double> factors) implements BankStatementAuditModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(BankStatementAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
