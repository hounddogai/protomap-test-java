package com.acme.finance.revrec.billing.template;

import java.util.ArrayList;
import java.util.List;

public record BillingTemplateAttemptsRangeRule(int min, int max) implements BillingTemplateRule {
    @Override
    public List<String> check(BillingTemplate item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
