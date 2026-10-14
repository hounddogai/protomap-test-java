package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.List;

public record GlobalCapitalCallMappingRequiredCategoryRule(String message) implements GlobalCapitalCallMappingRule {
    @Override
    public List<String> check(GlobalCapitalCallMapping item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
