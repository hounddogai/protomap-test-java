package com.acme.finance.investor.nav.template;

import java.util.ArrayList;
import java.util.List;

public record PrimaryNavTemplateRequiredCodeRule(String message) implements PrimaryNavTemplateRule {
    @Override
    public List<String> check(PrimaryNavTemplate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
