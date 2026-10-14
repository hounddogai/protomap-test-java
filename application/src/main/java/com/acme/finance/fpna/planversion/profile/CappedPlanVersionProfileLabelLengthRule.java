package com.acme.finance.fpna.planversion.profile;

import java.util.ArrayList;
import java.util.List;

public record CappedPlanVersionProfileLabelLengthRule(int maxLength) implements CappedPlanVersionProfileRule {
    @Override
    public List<String> check(CappedPlanVersionProfile item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
