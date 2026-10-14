package com.acme.finance.closeops.periodclose.allocation;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseProfileRequiredCodeRule(String message) implements PeriodCloseProfileRule {
    @Override
    public List<String> check(PeriodCloseProfile item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
