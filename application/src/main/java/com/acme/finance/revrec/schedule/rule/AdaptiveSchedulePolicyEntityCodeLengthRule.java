package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveSchedulePolicyEntityCodeLengthRule(int maxLength) implements AdaptiveSchedulePolicyRule {
    @Override
    public List<String> check(AdaptiveSchedulePolicy item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
