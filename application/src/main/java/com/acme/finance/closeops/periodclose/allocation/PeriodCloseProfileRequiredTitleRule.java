package com.acme.finance.closeops.periodclose.allocation;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseProfileRequiredTitleRule(String message) implements PeriodCloseProfileRule {
    @Override
    public List<String> check(PeriodCloseProfile item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
