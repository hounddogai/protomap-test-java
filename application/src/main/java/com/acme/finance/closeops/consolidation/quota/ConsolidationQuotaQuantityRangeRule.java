package com.acme.finance.closeops.consolidation.quota;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationQuotaQuantityRangeRule(int min, int max) implements ConsolidationQuotaRule {
    @Override
    public List<String> check(ConsolidationQuota item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
