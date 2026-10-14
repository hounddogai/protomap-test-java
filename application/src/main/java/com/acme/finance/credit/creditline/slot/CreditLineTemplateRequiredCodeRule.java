package com.acme.finance.credit.creditline.slot;

import java.util.ArrayList;
import java.util.List;

public record CreditLineTemplateRequiredCodeRule(String message) implements CreditLineTemplateRule {
    @Override
    public List<String> check(CreditLineTemplate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
