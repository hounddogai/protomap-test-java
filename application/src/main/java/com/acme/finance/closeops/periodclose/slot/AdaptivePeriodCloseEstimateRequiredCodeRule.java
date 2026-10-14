package com.acme.finance.closeops.periodclose.slot;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePeriodCloseEstimateRequiredCodeRule(String message) implements AdaptivePeriodCloseEstimateRule {
    @Override
    public List<String> check(AdaptivePeriodCloseEstimate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
