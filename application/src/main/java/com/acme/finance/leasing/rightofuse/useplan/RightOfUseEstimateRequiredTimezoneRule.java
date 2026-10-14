package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseEstimateRequiredTimezoneRule(String message) implements RightOfUseEstimateRule {
    @Override
    public List<String> check(RightOfUseEstimate item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
