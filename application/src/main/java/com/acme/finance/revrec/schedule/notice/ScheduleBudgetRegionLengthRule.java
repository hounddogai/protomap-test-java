package com.acme.finance.revrec.schedule.notice;

import java.util.ArrayList;
import java.util.List;

public record ScheduleBudgetRegionLengthRule(int maxLength) implements ScheduleBudgetRule {
    @Override
    public List<String> check(ScheduleBudget item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
