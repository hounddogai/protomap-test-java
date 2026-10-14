package com.acme.finance.leasing.rightofuse.digest;

import java.util.ArrayList;
import java.util.List;

public record RegionalRightOfUseBudgetRequiredCodeRule(String message) implements RegionalRightOfUseBudgetRule {
    @Override
    public List<String> check(RegionalRightOfUseBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
