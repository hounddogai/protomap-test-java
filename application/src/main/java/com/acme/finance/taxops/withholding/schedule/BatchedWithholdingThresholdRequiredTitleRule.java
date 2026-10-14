package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.List;

public record BatchedWithholdingThresholdRequiredTitleRule(String message) implements BatchedWithholdingThresholdRule {
    @Override
    public List<String> check(BatchedWithholdingThreshold item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
