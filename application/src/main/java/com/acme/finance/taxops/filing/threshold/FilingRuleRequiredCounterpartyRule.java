package com.acme.finance.taxops.filing.threshold;

import java.util.ArrayList;
import java.util.List;

public record FilingRuleRequiredCounterpartyRule(String message) implements FilingRuleRule {
    @Override
    public List<String> check(FilingRule item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
