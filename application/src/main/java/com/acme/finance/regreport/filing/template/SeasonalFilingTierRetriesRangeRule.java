package com.acme.finance.regreport.filing.template;

import java.util.ArrayList;
import java.util.List;

public record SeasonalFilingTierRetriesRangeRule(int min, int max) implements SeasonalFilingTierRule {
    @Override
    public List<String> check(SeasonalFilingTier item) {
        int value = item.getRetries();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("retries %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("retries %s is above %s", value, max));
        }
        return problems;
    }
}
