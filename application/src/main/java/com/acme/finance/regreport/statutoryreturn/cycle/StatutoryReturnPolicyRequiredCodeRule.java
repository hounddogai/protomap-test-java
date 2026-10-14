package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnPolicyRequiredCodeRule(String message) implements StatutoryReturnPolicyRule {
    @Override
    public List<String> check(StatutoryReturnPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
