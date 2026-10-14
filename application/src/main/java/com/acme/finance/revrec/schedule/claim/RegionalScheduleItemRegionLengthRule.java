package com.acme.finance.revrec.schedule.claim;

import java.util.ArrayList;
import java.util.List;

public record RegionalScheduleItemRegionLengthRule(int maxLength) implements RegionalScheduleItemRule {
    @Override
    public List<String> check(RegionalScheduleItem item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
