package com.acme.finance.fpna.variance.template;

import java.util.ArrayList;
import java.util.List;

public record CappedVarianceTemplateExpiresAtRangeRule(int min, int max) implements CappedVarianceTemplateRule {
    @Override
    public List<String> check(CappedVarianceTemplate item) {
        int value = item.getExpiresAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("expires at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("expires at %s is above %s", value, max));
        }
        return problems;
    }
}
