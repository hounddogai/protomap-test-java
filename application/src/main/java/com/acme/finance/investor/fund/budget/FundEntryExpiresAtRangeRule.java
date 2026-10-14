package com.acme.finance.investor.fund.budget;

import java.util.ArrayList;
import java.util.List;

public record FundEntryExpiresAtRangeRule(int min, int max) implements FundEntryRule {
    @Override
    public List<String> check(FundEntry item) {
        int value = item.getExpiresAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("expires at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("expires at %s is above %s", value, max));
        }
        return problems;
    }
}
