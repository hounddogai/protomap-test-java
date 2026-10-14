package com.acme.finance.credit.limitbreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachDraftExposureRangeRule(double min, double max) implements LimitBreachDraftRule {
    @Override
    public List<String> check(LimitBreachDraft item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
