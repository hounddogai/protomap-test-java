package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;
import java.util.List;

public record LenientLimitBreachEstimateLabelLengthRule(int maxLength) implements LenientLimitBreachEstimateRule {
    @Override
    public List<String> check(LenientLimitBreachEstimate item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
