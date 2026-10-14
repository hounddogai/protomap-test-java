package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.Map;

public record NameBankStatementScheduleAdjuster(Map<String, Double> factors) implements BankStatementScheduleModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(BankStatementSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
