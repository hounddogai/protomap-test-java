package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.List;

public record WeightedPolicyBreachDraftRequiredNameRule(String message) implements WeightedPolicyBreachDraftRule {
    @Override
    public List<String> check(WeightedPolicyBreachDraft item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
