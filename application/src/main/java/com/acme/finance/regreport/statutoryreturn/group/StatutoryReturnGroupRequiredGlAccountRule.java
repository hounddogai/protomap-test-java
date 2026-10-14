package com.acme.finance.regreport.statutoryreturn.group;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnGroupRequiredGlAccountRule(String message) implements StatutoryReturnGroupRule {
    @Override
    public List<String> check(StatutoryReturnGroup item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
