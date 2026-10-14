package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnRequestRequiredCodeRule(String message) implements StatutoryReturnRequestRule {
    @Override
    public List<String> check(StatutoryReturnRequest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
