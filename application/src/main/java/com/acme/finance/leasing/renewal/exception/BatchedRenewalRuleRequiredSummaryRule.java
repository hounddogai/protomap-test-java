package com.acme.finance.leasing.renewal.exception;

import java.util.ArrayList;
import java.util.List;

public record BatchedRenewalRuleRequiredSummaryRule(String message) implements BatchedRenewalRuleRule {
    @Override
    public List<String> check(BatchedRenewalRule item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
