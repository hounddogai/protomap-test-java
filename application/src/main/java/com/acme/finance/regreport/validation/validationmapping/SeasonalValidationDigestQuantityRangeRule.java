package com.acme.finance.regreport.validation.validationmapping;

import java.util.ArrayList;
import java.util.List;

public record SeasonalValidationDigestQuantityRangeRule(int min, int max) implements SeasonalValidationDigestRule {
    @Override
    public List<String> check(SeasonalValidationDigest item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
