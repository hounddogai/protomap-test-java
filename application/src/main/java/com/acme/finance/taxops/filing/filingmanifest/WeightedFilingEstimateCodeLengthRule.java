package com.acme.finance.taxops.filing.filingmanifest;

import java.util.ArrayList;
import java.util.List;

public record WeightedFilingEstimateCodeLengthRule(int maxLength) implements WeightedFilingEstimateRule {
    @Override
    public List<String> check(WeightedFilingEstimate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
