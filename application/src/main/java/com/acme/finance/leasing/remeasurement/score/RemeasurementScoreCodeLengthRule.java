package com.acme.finance.leasing.remeasurement.score;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementScoreCodeLengthRule(int maxLength) implements RemeasurementScoreRule {
    @Override
    public List<String> check(RemeasurementScore item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
