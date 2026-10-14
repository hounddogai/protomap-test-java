package com.acme.finance.regreport.validation.request;

import java.util.ArrayList;
import java.util.List;

public record ValidationRequestExposureRangeRule(double min, double max) implements ValidationRequestRule {
    @Override
    public List<String> check(ValidationRequest item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
