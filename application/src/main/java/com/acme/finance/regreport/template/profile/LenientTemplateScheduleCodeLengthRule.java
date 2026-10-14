package com.acme.finance.regreport.template.profile;

import java.util.ArrayList;
import java.util.List;

public record LenientTemplateScheduleCodeLengthRule(int maxLength) implements LenientTemplateScheduleRule {
    @Override
    public List<String> check(LenientTemplateSchedule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
