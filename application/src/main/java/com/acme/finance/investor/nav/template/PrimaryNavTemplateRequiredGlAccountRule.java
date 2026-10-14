package com.acme.finance.investor.nav.template;

import java.util.ArrayList;
import java.util.List;

public record PrimaryNavTemplateRequiredGlAccountRule(String message) implements PrimaryNavTemplateRule {
    @Override
    public List<String> check(PrimaryNavTemplate item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
