package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.List;

public record FallbackCreditLineProfilePriorityRangeRule(int min, int max) implements FallbackCreditLineProfileRule {
    @Override
    public List<String> check(FallbackCreditLineProfile item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
