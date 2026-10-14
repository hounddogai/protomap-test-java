package com.acme.finance.taxops.provision.summary;

import java.util.ArrayList;
import java.util.List;

public record LenientProvisionCycleTenorDaysRangeRule(int min, int max) implements LenientProvisionCycleRule {
    @Override
    public List<String> check(LenientProvisionCycle item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
