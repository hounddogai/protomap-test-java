package com.acme.finance.regreport.validation.segment;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveValidationScheduleCodeLengthRule(int maxLength) implements AdaptiveValidationScheduleRule {
    @Override
    public List<String> check(AdaptiveValidationSchedule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
