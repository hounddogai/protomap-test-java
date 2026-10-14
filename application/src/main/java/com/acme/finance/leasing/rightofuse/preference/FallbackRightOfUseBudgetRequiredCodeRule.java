package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.List;

public record FallbackRightOfUseBudgetRequiredCodeRule(String message) implements FallbackRightOfUseBudgetRule {
    @Override
    public List<String> check(FallbackRightOfUseBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
