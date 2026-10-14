package com.acme.finance.taxops.filing.filingforecast;

import java.util.ArrayList;
import java.util.List;

public record SeasonalFilingEstimateCodeLengthRule(int maxLength) implements SeasonalFilingEstimateRule {
    @Override
    public List<String> check(SeasonalFilingEstimate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
