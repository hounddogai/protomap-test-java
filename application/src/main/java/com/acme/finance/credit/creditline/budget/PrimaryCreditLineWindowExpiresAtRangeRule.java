package com.acme.finance.credit.creditline.budget;

import java.util.ArrayList;
import java.util.List;

public record PrimaryCreditLineWindowExpiresAtRangeRule(int min, int max) implements PrimaryCreditLineWindowRule {
    @Override
    public List<String> check(PrimaryCreditLineWindow item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
