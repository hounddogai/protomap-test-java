package com.acme.finance.revrec.schedule.claim;

import java.util.ArrayList;
import java.util.List;

public record RegionalScheduleItemRequiredRegionRule(String message) implements RegionalScheduleItemRule {
    @Override
    public List<String> check(RegionalScheduleItem item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
