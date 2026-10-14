package com.acme.finance.credit.limitbreach.digest;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachDigestValueDateRangeRule(int min, int max) implements LimitBreachDigestRule {
    @Override
    public List<String> check(LimitBreachDigest item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
