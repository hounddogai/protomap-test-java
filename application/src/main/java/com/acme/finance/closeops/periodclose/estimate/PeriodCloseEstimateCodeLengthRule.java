package com.acme.finance.closeops.periodclose.estimate;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseEstimateCodeLengthRule(int maxLength) implements PeriodCloseEstimateRule {
    @Override
    public List<String> check(PeriodCloseEstimate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
