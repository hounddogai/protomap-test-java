package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;
import java.util.List;

public record LenientLimitBreachEstimateGlAccountLengthRule(int maxLength) implements LenientLimitBreachEstimateRule {
    @Override
    public List<String> check(LenientLimitBreachEstimate item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
