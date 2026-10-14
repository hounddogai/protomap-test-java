package com.acme.finance.regreport.filing.tier;

import java.util.ArrayList;
import java.util.List;

public record StrictFilingRequestUpdatedAtRangeRule(int min, int max) implements StrictFilingRequestRule {
    @Override
    public List<String> check(StrictFilingRequest item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
