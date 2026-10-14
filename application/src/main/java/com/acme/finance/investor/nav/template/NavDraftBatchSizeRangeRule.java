package com.acme.finance.investor.nav.template;

import java.util.ArrayList;
import java.util.List;

public record NavDraftBatchSizeRangeRule(int min, int max) implements NavDraftRule {
    @Override
    public List<String> check(NavDraft item) {
        int value = item.getBatchSize();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("batch size %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("batch size %s is above %s", value, max));
        }
        return problems;
    }
}
