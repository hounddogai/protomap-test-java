package com.acme.finance.credit.exposure.entry;

import java.util.ArrayList;
import java.util.List;

public record TieredExposureQuotaQuantityRangeRule(int min, int max) implements TieredExposureQuotaRule {
    @Override
    public List<String> check(TieredExposureQuota item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
