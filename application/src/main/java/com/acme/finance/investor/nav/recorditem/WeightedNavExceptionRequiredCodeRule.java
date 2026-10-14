package com.acme.finance.investor.nav.recorditem;

import java.util.ArrayList;
import java.util.List;

public record WeightedNavExceptionRequiredCodeRule(String message) implements WeightedNavExceptionRule {
    @Override
    public List<String> check(WeightedNavException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
