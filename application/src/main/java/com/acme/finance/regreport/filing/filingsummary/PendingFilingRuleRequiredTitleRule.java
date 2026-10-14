package com.acme.finance.regreport.filing.filingsummary;

import java.util.ArrayList;
import java.util.List;

public record PendingFilingRuleRequiredTitleRule(String message) implements PendingFilingRuleRule {
    @Override
    public List<String> check(PendingFilingRule item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
