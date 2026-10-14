package com.acme.finance.fpna.planversion.bundle;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionVarianceCodeLengthRule(int maxLength) implements PlanVersionVarianceRule {
    @Override
    public List<String> check(PlanVersionVariance item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
