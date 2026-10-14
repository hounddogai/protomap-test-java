package com.acme.finance.regreport.filing.filingsummary;

import java.util.ArrayList;
import java.util.List;

public record PendingFilingRuleVersionRangeRule(int min, int max) implements PendingFilingRuleRule {
    @Override
    public List<String> check(PendingFilingRule item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
