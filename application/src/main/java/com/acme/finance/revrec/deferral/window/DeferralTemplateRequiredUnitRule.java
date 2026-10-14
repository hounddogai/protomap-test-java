package com.acme.finance.revrec.deferral.window;

import java.util.ArrayList;
import java.util.List;

public record DeferralTemplateRequiredUnitRule(String message) implements DeferralTemplateRule {
    @Override
    public List<String> check(DeferralTemplate item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
