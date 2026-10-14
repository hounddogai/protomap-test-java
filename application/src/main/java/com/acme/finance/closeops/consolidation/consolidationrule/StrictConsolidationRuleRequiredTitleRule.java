package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.ArrayList;
import java.util.List;

public record StrictConsolidationRuleRequiredTitleRule(String message) implements StrictConsolidationRuleRule {
    @Override
    public List<String> check(StrictConsolidationRule item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
