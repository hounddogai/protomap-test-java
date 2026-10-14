package com.acme.finance.investor.nav.template;

import java.util.ArrayList;
import java.util.List;

public record NavDraftThresholdRangeRule(double min, double max) implements NavDraftRule {
    @Override
    public List<String> check(NavDraft item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
