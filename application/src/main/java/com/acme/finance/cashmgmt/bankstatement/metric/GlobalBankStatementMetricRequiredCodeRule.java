package com.acme.finance.cashmgmt.bankstatement.metric;

import java.util.ArrayList;
import java.util.List;

public record GlobalBankStatementMetricRequiredCodeRule(String message) implements GlobalBankStatementMetricRule {
    @Override
    public List<String> check(GlobalBankStatementMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
