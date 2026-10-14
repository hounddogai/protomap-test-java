package com.acme.finance.regreport.filing.baseline;

import java.util.ArrayList;
import java.util.List;

public record CappedFilingBaselineLimitRangeRule(int min, int max) implements CappedFilingBaselineRule {
    @Override
    public List<String> check(CappedFilingBaseline item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
