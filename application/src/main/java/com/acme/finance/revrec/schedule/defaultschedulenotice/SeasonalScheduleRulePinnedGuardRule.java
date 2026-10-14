package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.ArrayList;
import java.util.List;

public record SeasonalScheduleRulePinnedGuardRule(int limit) implements SeasonalScheduleRuleRule {
    @Override
    public List<String> check(SeasonalScheduleRule item) {
        if (item.isPinned() && item.getBookingDate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("booking date %s exceeds %s while pinned", item.getBookingDate(), limit)));
        }
        return new ArrayList<>();
    }
}
