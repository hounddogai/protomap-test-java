package com.acme.finance.regreport.template.profile;

import java.util.ArrayList;
import java.util.List;

public record LenientTemplateScheduleTitleLengthRule(int maxLength) implements LenientTemplateScheduleRule {
    @Override
    public List<String> check(LenientTemplateSchedule item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
