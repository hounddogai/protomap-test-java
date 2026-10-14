package com.acme.finance.taxops.withholding.slot;

import java.util.ArrayList;
import java.util.List;

public record WithholdingEstimateRequiredCodeRule(String message) implements WithholdingEstimateRule {
    @Override
    public List<String> check(WithholdingEstimate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
