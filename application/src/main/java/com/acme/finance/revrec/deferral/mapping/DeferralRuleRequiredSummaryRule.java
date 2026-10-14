package com.acme.finance.revrec.deferral.mapping;

import java.util.ArrayList;
import java.util.List;

public record DeferralRuleRequiredSummaryRule(String message) implements DeferralRuleRule {
    @Override
    public List<String> check(DeferralRule item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
