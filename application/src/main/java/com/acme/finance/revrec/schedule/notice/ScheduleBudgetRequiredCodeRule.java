package com.acme.finance.revrec.schedule.notice;

import java.util.ArrayList;
import java.util.List;

public record ScheduleBudgetRequiredCodeRule(String message) implements ScheduleBudgetRule {
    @Override
    public List<String> check(ScheduleBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
