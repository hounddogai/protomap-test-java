package com.acme.finance.leasing.remeasurement.rule;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementRuleCodeLengthRule(int maxLength) implements RemeasurementRuleRule {
    @Override
    public List<String> check(RemeasurementRule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
