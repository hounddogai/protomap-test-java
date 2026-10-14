package com.acme.finance.regreport.validation.target;

import java.util.ArrayList;
import java.util.List;

public record ValidationTargetFloorValueRangeRule(double min, double max) implements ValidationTargetRule {
    @Override
    public List<String> check(ValidationTarget item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
