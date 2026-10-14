package com.acme.finance.closeops.consolidation.rule;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationRuleRequiredLabelRule(String message) implements ConsolidationRuleRule {
    @Override
    public List<String> check(ConsolidationRule item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
