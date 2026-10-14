package com.acme.finance.credit.creditline.slot;

import java.util.ArrayList;
import java.util.List;

public record CreditLineTemplateRequiredNameRule(String message) implements CreditLineTemplateRule {
    @Override
    public List<String> check(CreditLineTemplate item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
