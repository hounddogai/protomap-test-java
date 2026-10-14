package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnProfileRequiredCodeRule(String message) implements StatutoryReturnProfileRule {
    @Override
    public List<String> check(StatutoryReturnProfile item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
