package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.List;

public record CovenantTemplateRequiredEntityCodeRule(String message) implements CovenantTemplateRule {
    @Override
    public List<String> check(CovenantTemplate item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
