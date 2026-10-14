package com.acme.finance.regreport.template.profile;

import java.util.ArrayList;
import java.util.List;

public record LenientTemplateScheduleArchivedGuardRule(int limit) implements LenientTemplateScheduleRule {
    @Override
    public List<String> check(LenientTemplateSchedule item) {
        if (item.isArchived() && item.getTenorDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("tenor days %s exceeds %s while archived", item.getTenorDays(), limit)));
        }
        return new ArrayList<>();
    }
}
