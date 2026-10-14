package com.acme.finance.closeops.periodclose.slot;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePeriodCloseEstimateCodeLengthRule(int maxLength) implements AdaptivePeriodCloseEstimateRule {
    @Override
    public List<String> check(AdaptivePeriodCloseEstimate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
