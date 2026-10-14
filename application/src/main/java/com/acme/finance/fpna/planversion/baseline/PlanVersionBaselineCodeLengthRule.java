package com.acme.finance.fpna.planversion.baseline;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionBaselineCodeLengthRule(int maxLength) implements PlanVersionBaselineRule {
    @Override
    public List<String> check(PlanVersionBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
