package com.acme.finance.regreport.template.window;

import java.util.ArrayList;
import java.util.List;

public record TemplateWindowExposureRangeRule(double min, double max) implements TemplateWindowRule {
    @Override
    public List<String> check(TemplateWindow item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
