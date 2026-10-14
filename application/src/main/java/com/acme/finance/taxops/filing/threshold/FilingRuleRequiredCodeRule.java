package com.acme.finance.taxops.filing.threshold;

import java.util.ArrayList;
import java.util.List;

public record FilingRuleRequiredCodeRule(String message) implements FilingRuleRule {
    @Override
    public List<String> check(FilingRule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
