package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.List;

public record BatchedWithholdingThresholdRequiredCategoryRule(
        String message) implements BatchedWithholdingThresholdRule {
    @Override
    public List<String> check(BatchedWithholdingThreshold item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
