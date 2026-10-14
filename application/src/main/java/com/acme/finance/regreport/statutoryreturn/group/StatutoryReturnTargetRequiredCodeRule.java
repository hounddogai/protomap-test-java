package com.acme.finance.regreport.statutoryreturn.group;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnTargetRequiredCodeRule(String message) implements StatutoryReturnTargetRule {
    @Override
    public List<String> check(StatutoryReturnTarget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
