package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.ArrayList;
import java.util.List;

public record LegacyScheduleManifestTenorDaysRangeRule(int min, int max) implements LegacyScheduleManifestRule {
    @Override
    public List<String> check(LegacyScheduleManifest item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
