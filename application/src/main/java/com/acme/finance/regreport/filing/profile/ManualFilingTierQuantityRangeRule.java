package com.acme.finance.regreport.filing.profile;

import java.util.ArrayList;
import java.util.List;

public record ManualFilingTierQuantityRangeRule(int min, int max) implements ManualFilingTierRule {
    @Override
    public List<String> check(ManualFilingTier item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
