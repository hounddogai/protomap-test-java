package com.acme.finance.regreport.validation.validationrequest;

import java.util.ArrayList;
import java.util.List;

public record RegionalValidationVarianceFloorValueRangeRule(
        double min,
        double max) implements RegionalValidationVarianceRule {
    @Override
    public List<String> check(RegionalValidationVariance item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
