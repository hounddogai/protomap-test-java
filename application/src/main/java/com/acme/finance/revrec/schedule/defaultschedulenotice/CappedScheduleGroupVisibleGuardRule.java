package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.ArrayList;
import java.util.List;

public record CappedScheduleGroupVisibleGuardRule(double limit) implements CappedScheduleGroupRule {
    @Override
    public List<String> check(CappedScheduleGroup item) {
        if (item.isVisible() && item.getFxRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("fx rate %s exceeds %s while visible", item.getFxRate(), limit)));
        }
        return new ArrayList<>();
    }
}
