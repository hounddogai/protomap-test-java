package com.acme.finance.closeops.elimination.eliminationpolicy;

import java.util.ArrayList;
import java.util.List;

public record FallbackEliminationExceptionRequiredCodeRule(String message) implements FallbackEliminationExceptionRule {
    @Override
    public List<String> check(FallbackEliminationException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
