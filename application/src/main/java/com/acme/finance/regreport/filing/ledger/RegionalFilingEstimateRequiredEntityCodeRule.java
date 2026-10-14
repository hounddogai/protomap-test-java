package com.acme.finance.regreport.filing.ledger;

import java.util.ArrayList;
import java.util.List;

public record RegionalFilingEstimateRequiredEntityCodeRule(String message) implements RegionalFilingEstimateRule {
    @Override
    public List<String> check(RegionalFilingEstimate item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
