package com.acme.finance.cashmgmt.bankstatement.metric;

import java.util.ArrayList;
import java.util.List;

public record GlobalBankStatementMetricRequiredUnitRule(String message) implements GlobalBankStatementMetricRule {
    @Override
    public List<String> check(GlobalBankStatementMetric item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
