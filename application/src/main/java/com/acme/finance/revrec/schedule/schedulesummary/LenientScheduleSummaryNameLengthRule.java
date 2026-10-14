package com.acme.finance.revrec.schedule.schedulesummary;

import java.util.ArrayList;
import java.util.List;

public record LenientScheduleSummaryNameLengthRule(int maxLength) implements LenientScheduleSummaryRule {
    @Override
    public List<String> check(LenientScheduleSummary item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
