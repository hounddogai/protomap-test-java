package com.acme.finance.credit.creditline.plan;

import java.util.ArrayList;
import java.util.List;

public record CreditLineProfileRetriesRangeRule(int min, int max) implements CreditLineProfileRule {
    @Override
    public List<String> check(CreditLineProfile item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
