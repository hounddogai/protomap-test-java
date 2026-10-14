package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public record CappedScheduleSummaryCodeLengthRule(int maxLength) implements CappedScheduleSummaryRule {
    @Override
    public List<String> check(CappedScheduleSummary item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
