package com.acme.finance.regreport.statutoryreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record SeasonalStatutoryReturnGroupCreatedAtRangeRule(
        int min,
        int max) implements SeasonalStatutoryReturnGroupRule {
    @Override
    public List<String> check(SeasonalStatutoryReturnGroup item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
