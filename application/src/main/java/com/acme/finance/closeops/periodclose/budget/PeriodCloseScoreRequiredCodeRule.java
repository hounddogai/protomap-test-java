package com.acme.finance.closeops.periodclose.budget;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseScoreRequiredCodeRule(String message) implements PeriodCloseScoreRule {
    @Override
    public List<String> check(PeriodCloseScore item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
