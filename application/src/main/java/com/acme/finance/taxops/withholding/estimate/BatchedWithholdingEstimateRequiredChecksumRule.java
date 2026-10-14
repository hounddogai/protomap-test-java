package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.List;

public record BatchedWithholdingEstimateRequiredChecksumRule(String message) implements BatchedWithholdingEstimateRule {
    @Override
    public List<String> check(BatchedWithholdingEstimate item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
