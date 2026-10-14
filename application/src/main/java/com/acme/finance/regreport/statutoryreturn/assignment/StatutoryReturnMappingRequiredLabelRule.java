package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnMappingRequiredLabelRule(String message) implements StatutoryReturnMappingRule {
    @Override
    public List<String> check(StatutoryReturnMapping item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
