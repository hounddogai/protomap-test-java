package com.acme.finance.leasing.remeasurement.rollup;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementNoticeNameLengthRule(int maxLength) implements RemeasurementNoticeRule {
    @Override
    public List<String> check(RemeasurementNotice item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
