package com.acme.finance.revrec.schedule.notice;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveSchedulePlanCodeLengthRule(int maxLength) implements AdaptiveSchedulePlanRule {
    @Override
    public List<String> check(AdaptiveSchedulePlan item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
