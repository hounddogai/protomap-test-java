package com.acme.finance.regreport.filing.score;

import java.util.ArrayList;
import java.util.List;

public record FilingEstimateRequiredCodeRule(String message) implements FilingEstimateRule {
    @Override
    public List<String> check(FilingEstimate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
