package com.acme.finance.fpna.planversion.versionthreshold;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionProfileCurrencyLengthRule(int maxLength) implements PlanVersionProfileRule {
    @Override
    public List<String> check(PlanVersionProfile item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
