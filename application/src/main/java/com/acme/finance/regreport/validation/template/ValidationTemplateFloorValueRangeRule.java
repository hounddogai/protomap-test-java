package com.acme.finance.regreport.validation.template;

import java.util.ArrayList;
import java.util.List;

public record ValidationTemplateFloorValueRangeRule(double min, double max) implements ValidationTemplateRule {
    @Override
    public List<String> check(ValidationTemplate item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
