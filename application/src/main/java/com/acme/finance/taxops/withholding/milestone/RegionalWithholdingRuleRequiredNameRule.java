package com.acme.finance.taxops.withholding.milestone;

import java.util.ArrayList;
import java.util.List;

public record RegionalWithholdingRuleRequiredNameRule(String message) implements RegionalWithholdingRuleRule {
    @Override
    public List<String> check(RegionalWithholdingRule item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
