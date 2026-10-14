package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;
import java.util.List;

public record BankStatementMetricRequiredCodeRule(String message) implements BankStatementMetricRule {
    @Override
    public List<String> check(BankStatementMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
