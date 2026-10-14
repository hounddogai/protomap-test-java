package com.acme.finance.taxops.withholding.slot;

import java.util.ArrayList;
import java.util.List;

public record WithholdingEstimateRequiredNameRule(String message) implements WithholdingEstimateRule {
    @Override
    public List<String> check(WithholdingEstimate item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
