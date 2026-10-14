package com.acme.finance.fpna.planversion.baseline;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionGroupCodeLengthRule(int maxLength) implements PlanVersionGroupRule {
    @Override
    public List<String> check(PlanVersionGroup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
