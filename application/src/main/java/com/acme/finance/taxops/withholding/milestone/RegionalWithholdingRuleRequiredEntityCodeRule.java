package com.acme.finance.taxops.withholding.milestone;

import java.util.ArrayList;
import java.util.List;

public record RegionalWithholdingRuleRequiredEntityCodeRule(String message) implements RegionalWithholdingRuleRule {
    @Override
    public List<String> check(RegionalWithholdingRule item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
