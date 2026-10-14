package com.acme.finance.closeops.elimination.claim;

import java.util.ArrayList;
import java.util.List;

public record StrictEliminationExceptionRequiredCodeRule(String message) implements StrictEliminationExceptionRule {
    @Override
    public List<String> check(StrictEliminationException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
