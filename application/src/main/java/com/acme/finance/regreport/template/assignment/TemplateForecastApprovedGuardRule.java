package com.acme.finance.regreport.template.assignment;

import java.util.ArrayList;
import java.util.List;

public record TemplateForecastApprovedGuardRule(double limit) implements TemplateForecastRule {
    @Override
    public List<String> check(TemplateForecast item) {
        if (item.isApproved() && item.getMinimum() > limit) {
            return new ArrayList<>(List.of(
                    String.format("minimum %s exceeds %s while approved", item.getMinimum(), limit)));
        }
        return new ArrayList<>();
    }
}
