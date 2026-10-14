package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;

public record TemplateScheduleRequiredTitleRule(String message) implements TemplateScheduleRule {
    @Override
    public List<String> check(TemplateSchedule item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
