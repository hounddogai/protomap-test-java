package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallTemplateRequiredExternalRefRule(String message) implements CapitalCallTemplateRule {
    @Override
    public List<String> check(CapitalCallTemplate item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
